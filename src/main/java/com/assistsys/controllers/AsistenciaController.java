package com.assistsys.controllers;

import com.assistsys.models.Asistencia;
import com.assistsys.services.AsistenciaService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/asistencias")
public class AsistenciaController {


    @Autowired
    private AsistenciaService service;

    @Operation(summary = "Registra una nueva asistencia")
    @PostMapping
    public Asistencia registrar(@RequestBody Asistencia asistencia) {
        return service.registrar(asistencia);
    }

    @Operation(summary = "Lista todas las asistencias")
    @GetMapping
    public List<Asistencia> listar() {
        return service.listar();
    }

    @Operation(summary = "Busca una asistencia por ID")
    @GetMapping("/{id}")
    public Asistencia buscarPorId(@PathVariable Integer id) {
        return service.buscarPorId(id);
    }

    @Operation(summary = "Actualiza una asistencia existente")
    @PutMapping("/{id}")
    public Asistencia actualizar(@PathVariable Integer id, @RequestBody Asistencia asistencia) {
        return service.actualizar(id, asistencia);
    }

    @Operation(summary = "Registra el check-in de un empleado (hora actual)")
    @PostMapping("/checkin/{empleadoId}")
    public Asistencia checkIn(@PathVariable Integer empleadoId) {
        return service.checkIn(empleadoId);
    }

    @Operation(summary = "Registra el check-out de un empleado (hora actual)")
    @PostMapping("/checkout/{empleadoId}")
    public Asistencia checkOut(@PathVariable Integer empleadoId) {
        return service.checkOut(empleadoId);
    }

}
