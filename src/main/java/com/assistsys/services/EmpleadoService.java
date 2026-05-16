package com.assistsys.services;

import com.assistsys.models.Empleado;

import java.util.List;

public interface EmpleadoService {

    Empleado crear(Empleado empleado);

    List<Empleado> listar();

    Empleado buscarPorId(Integer id);

    Empleado actualizar(Integer id, Empleado empleado);

    void eliminar(Integer id);

}
