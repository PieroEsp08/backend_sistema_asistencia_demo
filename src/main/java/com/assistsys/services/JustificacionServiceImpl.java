package com.assistsys.services;

import com.assistsys.models.Justificacion;
import com.assistsys.repositories.JustificacionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JustificacionServiceImpl implements JustificacionService {

    @Autowired
    private JustificacionRepository repository;

    @Override
    public List<Justificacion> listar() {
        return repository.findAll();
    }

    @Override
    public Justificacion buscarPorId(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Justificación no encontrada"));
    }

    @Override
    public Justificacion registrar(Justificacion justificacion) {

        justificacion.setActivo(true);

        return repository.save(justificacion);
    }

    @Override
    public Justificacion actualizar(Integer id, Justificacion justificacion) {

        Justificacion existente = buscarPorId(id);

        existente.setFecha(justificacion.getFecha());
        existente.setTipo(justificacion.getTipo());
        existente.setMotivo(justificacion.getMotivo());
        existente.setArchivoUrl(justificacion.getArchivoUrl());
        existente.setEstado(justificacion.getEstado());
        existente.setEmpleado(justificacion.getEmpleado());
        existente.setRevisadoPor(justificacion.getRevisadoPor());
        existente.setActivo(justificacion.getActivo());

        return repository.save(existente);
    }

    @Override
    public void eliminar(Integer id) {

        Justificacion justificacion = buscarPorId(id);

        justificacion.setActivo(false);

        repository.save(justificacion);
    }
}
