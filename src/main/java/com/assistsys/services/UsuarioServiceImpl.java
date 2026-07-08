package com.assistsys.services;

import com.assistsys.models.Usuario;
import com.assistsys.repositories.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioServiceImpl implements UsuarioService {

    @Autowired
    private UsuarioRepository repository;

    @Override
    public Usuario crear(Usuario usuario) {
        return repository.save(usuario);
    }

    @Override
    public List<Usuario> listarTodos() {
        return repository.findAll();
    }

    @Override
    public List<Usuario> listarActivos() {
        return repository.findByActivoTrue();
    }

    @Override
    public Usuario buscarPorId(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
    }

    @Override
    public Usuario actualizar(Integer id, Usuario usuario) {

        Usuario existente = buscarPorId(id);

        existente.setUsername(usuario.getUsername());
        existente.setPassword(usuario.getPassword());
        existente.setRol(usuario.getRol());
        existente.setActivo(usuario.getActivo());

        return repository.save(existente);
    }

    @Override
    public void eliminar(Integer id) {

        Usuario usuario = buscarPorId(id);

        usuario.setActivo(false);

        repository.save(usuario);
    }
}
