package com.assistsys.controllers;

import com.assistsys.models.Horario;
import com.assistsys.services.HorarioService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/horarios")
@CrossOrigin(origins = "*")
public class HorarioController {

    @Autowired
    private HorarioService service;

    @Operation(summary = "Crea un nuevo horario")
    @PostMapping
    public Horario crear(@RequestBody Horario horario) {
        return service.crear(horario);
    }

    @Operation(summary = "Lista todos los horarios")
    @GetMapping
    public List<Horario> listarTodos() {
        return service.listarTodos();
    }

    @Operation(summary = "Lista todos los horarios activos")
    @GetMapping("/activos")
    public List<Horario> listarActivos() {
        return service.listarActivos();
    }

    @Operation(summary = "Busca un horario por ID")
    @GetMapping("/{id}")
    public Horario buscarPorId(@PathVariable Integer id) {
        return service.buscarPorId(id);
    }

    @Operation(summary = "Actualiza un horario")
    @PutMapping("/{id}")
    public Horario actualizar(@PathVariable Integer id, @RequestBody Horario horario) {
        return service.actualizar(id, horario);
    }

    @Operation(summary = "Desactiva un horario (eliminación lógica)")
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        service.eliminar(id);
    }


}
