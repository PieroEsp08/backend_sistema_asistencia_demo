package com.assistsys.controllers;

import com.assistsys.models.Empleado;
import com.assistsys.services.EmpleadoService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/empleados")
public class EmpleadoController {

    @Autowired
    private EmpleadoService service;

    @Operation(summary = "Crea un nuevo empleado")
    @PostMapping
    public Empleado crear(@RequestBody Empleado empleado) {
        return service.crear(empleado);
    }

    @Operation(summary = "Lista todos los empleados activos")
    @GetMapping
    public List<Empleado> listar() {
        return service.listar();
    }

    @Operation(summary = "Busca un empleado por ID")
    @GetMapping("/{id}")
    public Empleado buscarPorId(@PathVariable Integer id) {
        return service.buscarPorId(id);
    }

    @Operation(summary = "Actualiza un empleado existente")
    @PutMapping("/{id}")
    public Empleado actualizar(@PathVariable Integer id, @RequestBody Empleado empleado) {
        return service.actualizar(id, empleado);
    }

    @Operation(summary = "Desactiva un empleado (eliminación lógica)")
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        service.eliminar(id);
    }

}
