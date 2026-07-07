package com.assistsys.services;

import com.assistsys.enums.EstadoAsistencia;
import com.assistsys.models.Asistencia;
import com.assistsys.models.Empleado;
import com.assistsys.models.Horario;
import com.assistsys.repositories.AsistenciaRepository;
import com.assistsys.repositories.EmpleadoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Service
public class AsistenciaServiceImpl implements AsistenciaService  {

    @Autowired
    private AsistenciaRepository repository;

    @Autowired
    private EmpleadoRepository empleadoRepository;

    @Override
    public Asistencia registrar(Asistencia asistencia) {
        return repository.save(asistencia);
    }

    @Override
    public List<Asistencia> listar() {
        return repository.findAll();
    }

    @Override
    public Asistencia buscarPorId(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Asistencia no encontrada"));
    }

    @Override
    public Asistencia actualizar(Integer id, Asistencia asistencia) {

        Asistencia existente = buscarPorId(id);

        existente.setEmpleado(asistencia.getEmpleado());
        existente.setFecha(asistencia.getFecha());
        existente.setHoraEntrada(asistencia.getHoraEntrada());
        existente.setHoraSalida(asistencia.getHoraSalida());
        existente.setEstado(asistencia.getEstado());
        existente.setJustificada(asistencia.getJustificada());

        return repository.save(existente);
    }

    @Override
    public Asistencia checkIn(Integer empleadoId) {
        LocalDate hoy = LocalDate.now();
        LocalTime ahora = LocalTime.now();

        // 1. Evitar doble check-in el mismo día
        repository.findByEmpleadoIdAndFecha(empleadoId, hoy)
                .ifPresent(a -> {
                    throw new RuntimeException("El empleado ya registró asistencia hoy");
                });

        // 2. Buscar al empleado (y su horario)
        Empleado empleado = empleadoRepository.findById(empleadoId)
                .orElseThrow(() -> new RuntimeException("Empleado no encontrado"));

        // 3. Calcular si es tardanza según el horario asignado
        EstadoAsistencia estado = EstadoAsistencia.PRESENTE;
        Horario horario = empleado.getHorario();

        if (horario != null && horario.getHoraEntrada() != null) {
            LocalTime limite = horario.getHoraEntrada()
                    .plusMinutes(horario.getToleranciaMin() != null ? horario.getToleranciaMin() : 0);
            if (ahora.isAfter(limite)) {
                estado = EstadoAsistencia.TARDANZA;
            }
        }

        // 4. Crear y guardar el registro
        Asistencia asistencia = new Asistencia();
        asistencia.setEmpleado(empleado);
        asistencia.setFecha(hoy);
        asistencia.setHoraEntrada(ahora);
        asistencia.setEstado(estado);
        asistencia.setJustificada(false);

        return repository.save(asistencia);
    }

    @Override
    public Asistencia checkOut(Integer empleadoId) {
        LocalDate hoy = LocalDate.now();

        // 1. Buscar el registro de hoy para este empleado
        Asistencia asistencia = repository.findByEmpleadoIdAndFecha(empleadoId, hoy)
                .orElseThrow(() -> new RuntimeException("El empleado no tiene check-in registrado hoy"));

        // 2. Validar que no haya hecho check-out ya
        if (asistencia.getHoraSalida() != null) {
            throw new RuntimeException("El empleado ya registró su salida hoy");
        }

        // 3. Marcar la hora de salida
        asistencia.setHoraSalida(LocalTime.now());

        return repository.save(asistencia);
    }

}
