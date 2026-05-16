package com.assistsys.controllers;

import com.assistsys.models.Justificacion;
import com.assistsys.services.JustificacionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/justificaciones")
@CrossOrigin("*")
public class JustificacionController {

    @Autowired
    private JustificacionService service;

    @PostMapping
    public Justificacion registrar(@RequestBody Justificacion justificacion) {
        return service.registrar(justificacion);
    }

    @GetMapping
    public List<Justificacion> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Justificacion buscarPorId(@PathVariable Integer id) {
        return service.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public Justificacion actualizar(@PathVariable Integer id, @RequestBody Justificacion justificacion) {
        return service.actualizar(id, justificacion);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        service.eliminar(id);
    }

}
