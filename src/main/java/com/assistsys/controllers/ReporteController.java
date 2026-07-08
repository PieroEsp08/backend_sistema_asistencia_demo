package com.assistsys.controllers;

import com.assistsys.dto.ReporteEmpleadoDTO;
import com.assistsys.services.ReporteService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/reportes")
@CrossOrigin("*")
public class ReporteController {

    @Autowired
    private ReporteService reporteService;

    @Operation(summary = "Reporte general de todos los empleados en un rango de fechas")
    @GetMapping("/general")
    public ResponseEntity<List<ReporteEmpleadoDTO>> reporteGeneral(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate inicio,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fin) {
        return ResponseEntity.ok(reporteService.reporteGeneral(inicio, fin));
    }

    @Operation(summary = "Reporte de un empleado específico en un rango de fechas")
    @GetMapping("/empleado/{empleadoId}")
    public ResponseEntity<List<ReporteEmpleadoDTO>> reportePorEmpleado(
            @PathVariable Integer empleadoId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate inicio,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fin) {
        return ResponseEntity.ok(reporteService.reportePorEmpleado(empleadoId, inicio, fin));
    }

    @Operation(summary = "Reporte filtrado por área en un rango de fechas")
    @GetMapping("/area/{area}")
    public ResponseEntity<List<ReporteEmpleadoDTO>> reportePorArea(
            @PathVariable String area,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate inicio,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fin) {
        return ResponseEntity.ok(reporteService.reportePorArea(area, inicio, fin));
    }


}
