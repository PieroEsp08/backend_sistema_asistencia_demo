package com.assistsys.services;

import com.assistsys.models.Justificacion;

import java.util.List;

public interface JustificacionService {

    List<Justificacion> listar();

    Justificacion buscarPorId(Integer id);

    Justificacion registrar(Justificacion justificacion);

    Justificacion actualizar(Integer id, Justificacion justificacion);

    void eliminar(Integer id);

    List<Justificacion> listarPorEmpleado(Integer empleadoId);

    List<Justificacion> listarPendientes();

    Justificacion aprobar(Integer id, Integer adminId);

    Justificacion rechazar(Integer id, Integer adminId);



}
