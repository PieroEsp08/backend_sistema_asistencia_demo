package com.assistsys.services;

import com.assistsys.models.Horario;

import java.util.List;

public interface HorarioService {

    Horario crear(Horario horario);

    List<Horario> listarTodos();

    List<Horario> listarActivos();

    Horario buscarPorId(Integer id);

    Horario actualizar(Integer id, Horario horario);

    void eliminar(Integer id);

}
