package com.assistsys.services;

import com.assistsys.enums.EstadoAsistencia;
import com.assistsys.models.Asistencia;
import com.assistsys.repositories.AsistenciaRepository;
import com.assistsys.repositories.EmpleadoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class DashboardServiceImpl implements DashboardService{

    @Autowired
    private AsistenciaRepository asistenciaRepository;

    @Autowired
    private EmpleadoRepository empleadoRepository;

    @Override
    public long contarPorEstadoHoy(EstadoAsistencia estado) {
        return asistenciaRepository.countByFechaAndEstado(LocalDate.now(), estado);
    }

    @Override
    public double calcularPorcentajeAsistenciaHoy() {
        long total     = empleadoRepository.countByActivoTrue();
        long presentes = asistenciaRepository.countByFechaAndEstado(LocalDate.now(), EstadoAsistencia.PRESENTE);
        long tardanzas = asistenciaRepository.countByFechaAndEstado(LocalDate.now(), EstadoAsistencia.TARDANZA);

        if (total == 0) return 0;

        return (presentes + tardanzas) * 100.0 / total;
    }

    @Override
    public List<Object[]> obtenerAsistenciaSemana() {
        LocalDate lunes   = LocalDate.now().with(DayOfWeek.MONDAY);
        LocalDate viernes = LocalDate.now().with(DayOfWeek.FRIDAY);

        List<EstadoAsistencia> estados = List.of(
                EstadoAsistencia.PRESENTE,
                EstadoAsistencia.TARDANZA
        );

        return asistenciaRepository.countAsistenciaPorSemana(lunes, viernes, estados);
    }

    @Override
    public List<Object[]> obtenerAsistenciaPorArea() {
        List<EstadoAsistencia> estados = List.of(
                EstadoAsistencia.PRESENTE,
                EstadoAsistencia.TARDANZA
        );
        return asistenciaRepository.countAsistenciaPorArea(LocalDate.now(), estados);
    }

    @Override
    public List<Asistencia> obtenerEstadoEmpleadosHoy() {
        return asistenciaRepository.findByFecha(LocalDate.now());
    }

    @Override
    public List<Asistencia> obtenerUltimasEntradas() {
        return asistenciaRepository.findUltimasEntradasHoy(LocalDate.now());
    }

    @Override
    public List<Object[]> obtenerTop5Tardanzas() {
        LocalDate inicioMes = LocalDate.now().withDayOfMonth(1);
        LocalDate finMes    = LocalDate.now().withDayOfMonth(
                LocalDate.now().lengthOfMonth()
        );
        return asistenciaRepository.findTop5ConMasTardanzasMes(
                EstadoAsistencia.TARDANZA,
                inicioMes,
                finMes
        );
    }

}