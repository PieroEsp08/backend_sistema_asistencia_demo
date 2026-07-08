package com.assistsys.controllers;

import com.assistsys.models.Justificacion;
import com.assistsys.services.JustificacionService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/justificaciones")
@CrossOrigin("*")
public class JustificacionController {

    @Autowired
    private JustificacionService service;

    @Operation(summary = "Registra una nueva justificación")
    @PostMapping
    public Justificacion registrar(@RequestBody Justificacion justificacion) {
        return service.registrar(justificacion);
    }

    @Operation(summary = "Lista todas las justificaciones")
    @GetMapping
    public List<Justificacion> listar() {
        return service.listar();
    }

    @Operation(summary = "Busca una justificación por ID")
    @GetMapping("/{id}")
    public Justificacion buscarPorId(@PathVariable Integer id) {
        return service.buscarPorId(id);
    }

    @Operation(summary = "Actualiza una justificación")
    @PutMapping("/{id}")
    public Justificacion actualizar(@PathVariable Integer id, @RequestBody Justificacion justificacion) {
        return service.actualizar(id, justificacion);
    }

    @Operation(summary = "Elimina una justificación (eliminación lógica)")
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        service.eliminar(id);
    }

    @Operation(summary = "Lista todas las justificaciones de un empleado")
    @GetMapping("/empleado/{empleadoId}")
    public List<Justificacion> listarPorEmpleado(@PathVariable Integer empleadoId) {
        return service.listarPorEmpleado(empleadoId);
    }

    @Operation(summary = "Lista todas las justificaciones pendientes")
    @GetMapping("/pendientes")
    public List<Justificacion> listarPendientes() {
        return service.listarPendientes();
    }

    @Operation(summary = "Aprueba una justificación")
    @PatchMapping("/{id}/aprobar")
    public Justificacion aprobar(@PathVariable Integer id, @RequestParam Integer adminId) {
        return service.aprobar(id, adminId);
    }

    @Operation(summary = "Rechaza una justificación")
    @PatchMapping("/{id}/rechazar")
    public Justificacion rechazar(@PathVariable Integer id, @RequestParam Integer adminId) {
        return service.rechazar(id, adminId);
    }

}
