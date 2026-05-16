package com.assistsys.controllers;

import com.assistsys.models.Asistencia;
import com.assistsys.services.AsistenciaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/asistencias")
public class AsistenciaController {


    @Autowired
    private AsistenciaService service;

    @PostMapping
    public Asistencia registrar(@RequestBody Asistencia asistencia) {
        return service.registrar(asistencia);
    }

    @GetMapping
    public List<Asistencia> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Asistencia buscarPorId(@PathVariable Integer id) {
        return service.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public Asistencia actualizar(@PathVariable Integer id, @RequestBody Asistencia asistencia) {
        return service.actualizar(id, asistencia);
    }

}
