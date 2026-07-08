package com.assistsys.controllers;

import com.assistsys.dto.EmpleadoEstadoDTO;
import com.assistsys.enums.EstadoAsistencia;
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

    @Operation(summary = "Lista todos los empleados")
    @GetMapping
    public List<Empleado> listarTodos() {
        return service.listarTodos();
    }

    @Operation(summary = "Lista todos los empleados activos con su estado del día")
    @GetMapping("/activos")
    public List<EmpleadoEstadoDTO> listarActivos() {
        return service.listarEmpleadosConEstadoHoy();
    }

    @Operation(summary = "Lista empleados activos por área con su estado del día")
    @GetMapping("/area/{area}")
    public List<EmpleadoEstadoDTO> listarPorArea(@PathVariable String area) {
        return service.listarEmpleadosConEstadoHoyPorArea(area);
    }

    @Operation(summary = "Lista empleados activos filtrados por estado del día")
    @GetMapping("/estado/{estado}")
    public List<EmpleadoEstadoDTO> listarPorEstado(@PathVariable EstadoAsistencia estado) {
        return service.listarEmpleadosPorEstadoHoy(estado);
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
