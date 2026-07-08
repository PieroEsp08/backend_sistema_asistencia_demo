package com.assistsys.controllers;

import com.assistsys.models.Usuario;
import com.assistsys.services.UsuarioService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
@CrossOrigin(origins = "*")
public class UsuarioController {

    @Autowired
    private UsuarioService service;

    @Operation(summary = "Crea un nuevo usuario")
    @PostMapping
    public Usuario crear(@RequestBody Usuario usuario) {
        return service.crear(usuario);
    }

    @Operation(summary = "Lista todos los usuarios")
    @GetMapping
    public List<Usuario> listarTodos() {
        return service.listarTodos();
    }

    @Operation(summary = "Lista todos los usuarios activos")
    @GetMapping("/activos")
    public List<Usuario> listarActivos() {
        return service.listarActivos();
    }

    @Operation(summary = "Busca un usuario por ID")
    @GetMapping("/{id}")
    public Usuario buscarPorId(@PathVariable Integer id) {
        return service.buscarPorId(id);
    }

    @Operation(summary = "Actualiza un usuario")
    @PutMapping("/{id}")
    public Usuario actualizar(@PathVariable Integer id, @RequestBody Usuario usuario) {
        return service.actualizar(id, usuario);
    }

    @Operation(summary = "Desactiva un usuario (eliminación lógica)")
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        service.eliminar(id);
    }
}
