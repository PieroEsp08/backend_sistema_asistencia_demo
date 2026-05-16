package com.assistsys.services;

import com.assistsys.models.Asistencia;
import com.assistsys.repositories.AsistenciaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AsistenciaServiceImpl implements AsistenciaService  {

    @Autowired
    private AsistenciaRepository repository;

    @Override
    public Asistencia registrar(Asistencia asistencia) {
        return repository.save(asistencia);
    }

    @Override
    public List<Asistencia> listar() {
        return repository.findAll();
    }

    @Override
    public Asistencia buscarPorId(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Asistencia no encontrada"));
    }

    @Override
    public Asistencia actualizar(Integer id, Asistencia asistencia) {

        Asistencia existente = buscarPorId(id);

        existente.setEmpleado(asistencia.getEmpleado());
        existente.setFecha(asistencia.getFecha());
        existente.setHoraEntrada(asistencia.getHoraEntrada());
        existente.setHoraSalida(asistencia.getHoraSalida());
        existente.setEstado(asistencia.getEstado());
        existente.setJustificada(asistencia.getJustificada());

        return repository.save(existente);
    }

}
