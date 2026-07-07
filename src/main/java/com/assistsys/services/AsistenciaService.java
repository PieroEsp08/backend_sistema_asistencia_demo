package com.assistsys.services;

import com.assistsys.models.Asistencia;

import java.util.List;

public interface AsistenciaService {

    Asistencia registrar(Asistencia asistencia);

    List<Asistencia> listar();

    Asistencia buscarPorId(Integer id);

    Asistencia actualizar(Integer id, Asistencia asistencia);

    Asistencia checkIn(Integer empleadoId);

    Asistencia checkOut(Integer empleadoId);

}
