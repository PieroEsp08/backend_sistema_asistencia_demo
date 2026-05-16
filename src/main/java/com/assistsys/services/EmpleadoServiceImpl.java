package com.assistsys.services;

import com.assistsys.models.Empleado;
import com.assistsys.repositories.EmpleadoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmpleadoServiceImpl implements EmpleadoService {

    @Autowired
    private EmpleadoRepository repository;

    @Override
    public Empleado crear(Empleado empleado) {
        return repository.save(empleado);
    }

    @Override
    public List<Empleado> listar() {
        return repository.findAll();
    }

    @Override
    public Empleado buscarPorId(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Empleado no encontrado"));
    }

    @Override
    public Empleado actualizar(Integer id, Empleado empleado) {

        Empleado existente = buscarPorId(id);

        existente.setNombre(empleado.getNombre());
        existente.setArea(empleado.getArea());
        existente.setCargo(empleado.getCargo());
        existente.setUsuario(empleado.getUsuario());
        existente.setHorario(empleado.getHorario());
        existente.setActivo(empleado.getActivo());

        return repository.save(existente);
    }

    @Override
    public void eliminar(Integer id) {

        Empleado empleado = buscarPorId(id);

        empleado.setActivo(false);

        repository.save(empleado);
    }
}
