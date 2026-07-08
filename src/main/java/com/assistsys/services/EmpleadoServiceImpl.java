package com.assistsys.services;

import com.assistsys.dto.EmpleadoEstadoDTO;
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
public class EmpleadoServiceImpl implements EmpleadoService {

    @Autowired
    private EmpleadoRepository repository;

    @Autowired
    private AsistenciaRepository asistenciaRepository;

    @Override
    public Empleado crear(Empleado empleado) {
        return repository.save(empleado);
    }

    @Override
    public List<Empleado> listarTodos() {
        return repository.findAll();
    }

    @Override
    public List<EmpleadoEstadoDTO> listarEmpleadosConEstadoHoy() {
        List<Empleado> empleados = repository.findByActivoTrue();
        List<Asistencia> asistenciasHoy = asistenciaRepository.findByFecha(LocalDate.now());

        return empleados.stream().map(empleado -> {
            Asistencia asistencia = asistenciasHoy.stream()
                    .filter(a -> a.getEmpleado().getId().equals(empleado.getId()))
                    .findFirst()
                    .orElse(null);

            return new EmpleadoEstadoDTO(
                    empleado.getId(),
                    empleado.getNombre(),
                    empleado.getArea(),
                    empleado.getCargo(),
                    asistencia != null ? asistencia.getEstado() : null,
                    asistencia != null ? asistencia.getHoraEntrada() : null,
                    asistencia != null ? asistencia.getHoraSalida() : null
            );
        }).collect(Collectors.toList());
    }

    @Override
    public List<EmpleadoEstadoDTO> listarEmpleadosConEstadoHoyPorArea(String area) {
        List<Empleado> empleados = repository.findByAreaAndActivoTrue(area);
        List<Asistencia> asistenciasHoy = asistenciaRepository.findByFecha(LocalDate.now());

        return empleados.stream().map(empleado -> {
            Asistencia asistencia = asistenciasHoy.stream()
                    .filter(a -> a.getEmpleado().getId().equals(empleado.getId()))
                    .findFirst()
                    .orElse(null);

            return new EmpleadoEstadoDTO(
                    empleado.getId(),
                    empleado.getNombre(),
                    empleado.getArea(),
                    empleado.getCargo(),
                    asistencia != null ? asistencia.getEstado() : null,
                    asistencia != null ? asistencia.getHoraEntrada() : null,
                    asistencia != null ? asistencia.getHoraSalida() : null
            );
        }).collect(Collectors.toList());
    }

    @Override
    public List<EmpleadoEstadoDTO> listarEmpleadosPorEstadoHoy(EstadoAsistencia estado) {
        List<Empleado> empleados = repository.findByEstadoHoy(LocalDate.now(), estado);
        List<Asistencia> asistenciasHoy = asistenciaRepository.findByFecha(LocalDate.now());

        return empleados.stream().map(empleado -> {
            Asistencia asistencia = asistenciasHoy.stream()
                    .filter(a -> a.getEmpleado().getId().equals(empleado.getId()))
                    .findFirst()
                    .orElse(null);

            return new EmpleadoEstadoDTO(
                    empleado.getId(),
                    empleado.getNombre(),
                    empleado.getArea(),
                    empleado.getCargo(),
                    asistencia != null ? asistencia.getEstado() : null,
                    asistencia != null ? asistencia.getHoraEntrada() : null,
                    asistencia != null ? asistencia.getHoraSalida() : null
            );
        }).collect(Collectors.toList());
    }

    @Override
    public Empleado buscarPorId(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Empleado no encontrado"));
    }

    @Override
    public Empleado actualizar(Integer id, Empleado empleado) {

        Empleado existente = buscarPorId(id);

        existente.setNombre(empleado.getNombre());
        existente.setArea(empleado.getArea());
        existente.setCargo(empleado.getCargo());
        existente.setUsuario(empleado.getUsuario());
        existente.setHorario(empleado.getHorario());
        existente.setActivo(empleado.getActivo());

        return repository.save(existente);
    }

    @Override
    public void eliminar(Integer id) {

        Empleado empleado = buscarPorId(id);

        empleado.setActivo(false);

        repository.save(empleado);
    }
}
