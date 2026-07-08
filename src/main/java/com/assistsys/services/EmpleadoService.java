package com.assistsys.services;

import com.assistsys.dto.EmpleadoEstadoDTO;
import com.assistsys.enums.EstadoAsistencia;
import com.assistsys.models.Empleado;

import java.util.List;

public interface EmpleadoService {

    Empleado crear(Empleado empleado);

    List<Empleado> listarTodos();

    List<EmpleadoEstadoDTO> listarEmpleadosConEstadoHoy();

    List<EmpleadoEstadoDTO> listarEmpleadosConEstadoHoyPorArea(String area);

    List<EmpleadoEstadoDTO> listarEmpleadosPorEstadoHoy(EstadoAsistencia estado);

    Empleado buscarPorId(Integer id);

    Empleado actualizar(Integer id, Empleado empleado);

    void eliminar(Integer id);




}
