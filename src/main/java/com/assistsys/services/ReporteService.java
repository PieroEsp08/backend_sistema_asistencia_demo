package com.assistsys.services;

import com.assistsys.dto.ReporteEmpleadoDTO;

import java.time.LocalDate;
import java.util.List;

public interface ReporteService {

    // Reporte de todos los empleados en un rango de fechas
    List<ReporteEmpleadoDTO> reporteGeneral(LocalDate inicio, LocalDate fin);

    // Reporte de un empleado específico en un rango de fechas
    List<ReporteEmpleadoDTO> reportePorEmpleado(Integer empleadoId, LocalDate inicio, LocalDate fin);

    // Reporte filtrado por área en un rango de fechas
    List<ReporteEmpleadoDTO> reportePorArea(String area, LocalDate inicio, LocalDate fin);

}
