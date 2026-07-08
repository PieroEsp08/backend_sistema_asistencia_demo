package com.assistsys.services;

import com.assistsys.models.Usuario;

import java.util.List;

public interface UsuarioService {

    Usuario crear(Usuario usuario);

    List<Usuario> listarTodos();

    List<Usuario> listarActivos();

    Usuario buscarPorId(Integer id);

    Usuario actualizar(Integer id, Usuario usuario);

    void eliminar(Integer id);

}
