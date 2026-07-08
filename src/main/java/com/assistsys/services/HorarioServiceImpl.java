package com.assistsys.services;

import com.assistsys.models.Horario;
import com.assistsys.repositories.HorarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HorarioServiceImpl implements HorarioService {

    @Autowired
    private HorarioRepository repository;

    @Override
    public Horario crear(Horario horario) {
        return repository.save(horario);
    }

    @Override
    public List<Horario> listarTodos() {
        return repository.findAll();
    }

    @Override
    public List<Horario> listarActivos() {
        return repository.findByActivoTrue();
    }

    @Override
    public Horario buscarPorId(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Horario no encontrado"));
    }

    @Override
    public Horario actualizar(Integer id, Horario horario) {

        Horario existente = buscarPorId(id);

        existente.setNombre(horario.getNombre());
        existente.setHoraEntrada(horario.getHoraEntrada());
        existente.setHoraSalida(horario.getHoraSalida());
        existente.setToleranciaMin(horario.getToleranciaMin());
        existente.setActivo(horario.getActivo());

        return repository.save(existente);
    }

    @Override
    public void eliminar(Integer id) {

        Horario horario = buscarPorId(id);

        horario.setActivo(false);

        repository.save(horario);
    }
}
