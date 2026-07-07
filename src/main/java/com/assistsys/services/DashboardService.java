package com.assistsys.services;

import com.assistsys.enums.EstadoAsistencia;
import com.assistsys.models.Asistencia;

import java.util.List;

public interface DashboardService {

    long contarPorEstadoHoy(EstadoAsistencia estado);

    double calcularPorcentajeAsistenciaHoy();

    List<Object[]> obtenerAsistenciaSemana();

    List<Object[]> obtenerAsistenciaPorArea();

    List<Asistencia> obtenerEstadoEmpleadosHoy();

    List<Asistencia> obtenerUltimasEntradas();

    List<Object[]> obtenerTop5Tardanzas();

}
