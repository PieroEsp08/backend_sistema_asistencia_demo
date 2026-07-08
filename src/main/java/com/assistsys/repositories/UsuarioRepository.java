package com.assistsys.repositories;

import com.assistsys.models.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UsuarioRepository extends JpaRepository<Usuario,Integer> {

    List<Usuario> findByActivoTrue();

}
