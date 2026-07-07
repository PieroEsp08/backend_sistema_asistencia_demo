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

    @Operation(summary = "Actualiza una justificación existente")
    @PutMapping("/{id}")
    public Justificacion actualizar(@PathVariable Integer id, @RequestBody Justificacion justificacion) {
        return service.actualizar(id, justificacion);
    }

    @Operation(summary = "Elimina una justificación (eliminación lógica)")
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        service.eliminar(id);
    }

}
