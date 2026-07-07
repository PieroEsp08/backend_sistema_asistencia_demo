package com.assistsys.controllers;

import com.assistsys.enums.EstadoAsistencia;
import com.assistsys.services.DashboardService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    @Autowired
    private DashboardService dashboardService;

    @Operation(summary = "Obtiene todos los datos del dashboard")
    @GetMapping
    public ResponseEntity<Map<String, Object>> getDashboardHoy() {

        Map<String, Object> datos = new HashMap<>();

        datos.put("presentes", dashboardService.contarPorEstadoHoy(EstadoAsistencia.PRESENTE));
        datos.put("ausentes",  dashboardService.contarPorEstadoHoy(EstadoAsistencia.AUSENTE));
        datos.put("tardanzas", dashboardService.contarPorEstadoHoy(EstadoAsistencia.TARDANZA));
        datos.put("porcentajeAsistencia", dashboardService.calcularPorcentajeAsistenciaHoy());
        datos.put("asistenciaSemana",     dashboardService.obtenerAsistenciaSemana());
        datos.put("asistenciaPorArea", dashboardService.obtenerAsistenciaPorArea());
        datos.put("estadoEmpleadosHoy", dashboardService.obtenerEstadoEmpleadosHoy());
        datos.put("ultimasEntradas", dashboardService.obtenerUltimasEntradas());
        datos.put("top5Tardanzas", dashboardService.obtenerTop5Tardanzas());

        return ResponseEntity.ok(datos);
    }
}
