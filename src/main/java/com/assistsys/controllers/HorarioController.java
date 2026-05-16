package com.assistsys.controllers;

import com.assistsys.models.Horario;
import com.assistsys.services.HorarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/horarios")
@CrossOrigin(origins = "*")
public class HorarioController {

    @Autowired
    private HorarioService service;

    @PostMapping
    public Horario crear(@RequestBody Horario horario) {
        return service.crear(horario);
    }

    @GetMapping
    public List<Horario> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public Horario buscarPorId(@PathVariable Integer id) {
        return service.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public Horario actualizar(@PathVariable Integer id, @RequestBody Horario horario) {
        return service.actualizar(id, horario);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        service.eliminar(id);
    }


}
