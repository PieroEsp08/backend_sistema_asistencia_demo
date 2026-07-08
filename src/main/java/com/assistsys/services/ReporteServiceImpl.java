package com.assistsys.services;

import com.assistsys.dto.ReporteEmpleadoDTO;
import com.assistsys.enums.EstadoAsistencia;
import com.assistsys.models.Asistencia;
import com.assistsys.models.Empleado;
import com.assistsys.repositories.AsistenciaRepository;
import com.assistsys.repositories.EmpleadoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReporteServiceImpl implements ReporteService {

    @Autowired
    private AsistenciaRepository asistenciaRepository;

    @Autowired
    private EmpleadoRepository empleadoRepository;

    private ReporteEmpleadoDTO construirReporte(Empleado empleado, List<Asistencia> asistencias) {
        long diasTrabajados = asistencias.stream()
                .filter(a -> a.getEstado() == EstadoAsistencia.PRESENTE
                        || a.getEstado() == EstadoAsistencia.TARDANZA)
                .count();

        long tardanzas = asistencias.stream()
                .filter(a -> a.getEstado() == EstadoAsistencia.TARDANZA)
                .count();

        long ausencias = asistencias.stream()
                .filter(a -> a.getEstado() == EstadoAsistencia.AUSENTE)
                .count();

        long total = asistencias.size();
        double porcentaje = total == 0 ? 0 : diasTrabajados * 100.0 / total;

        return new ReporteEmpleadoDTO(
                empleado.getNombre(),
                empleado.getArea(),
                diasTrabajados,
                tardanzas,
                ausencias,
                porcentaje
        );
    }

    @Override
    public List<ReporteEmpleadoDTO> reporteGeneral(LocalDate inicio, LocalDate fin) {
        List<Empleado> empleados = empleadoRepository.findByActivoTrue();
        List<Asistencia> todasAsistencias = asistenciaRepository.findByFechaBetween(inicio, fin);

        return empleados.stream().map(empleado -> {
            List<Asistencia> asistenciasEmpleado = todasAsistencias.stream()
                    .filter(a -> a.getEmpleado().getId().equals(empleado.getId()))
                    .collect(Collectors.toList());
            return construirReporte(empleado, asistenciasEmpleado);
        }).collect(Collectors.toList());
    }

    @Override
    public List<ReporteEmpleadoDTO> reportePorEmpleado(Integer empleadoId, LocalDate inicio, LocalDate fin) {
        Empleado empleado = empleadoRepository.findById(empleadoId)
                .orElseThrow(() -> new RuntimeException("Empleado no encontrado"));

        List<Asistencia> asistencias = asistenciaRepository
                .findByEmpleadoIdAndFechaBetween(empleadoId, inicio, fin);

        return List.of(construirReporte(empleado, asistencias));
    }

    @Override
    public List<ReporteEmpleadoDTO> reportePorArea(String area, LocalDate inicio, LocalDate fin) {
        List<Empleado> empleados = empleadoRepository.findByAreaAndActivoTrue(area);
        List<Asistencia> todasAsistencias = asistenciaRepository.findByFechaBetween(inicio, fin);

        return empleados.stream().map(empleado -> {
            List<Asistencia> asistenciasEmpleado = todasAsistencias.stream()
                    .filter(a -> a.getEmpleado().getId().equals(empleado.getId()))
                    .collect(Collectors.toList());
            return construirReporte(empleado, asistenciasEmpleado);
        }).collect(Collectors.toList());
    }


}
