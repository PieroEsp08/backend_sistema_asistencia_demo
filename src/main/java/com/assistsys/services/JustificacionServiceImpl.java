package com.assistsys.services;

import com.assistsys.enums.EstadoJustificacion;
import com.assistsys.models.Justificacion;
import com.assistsys.models.Usuario;
import com.assistsys.repositories.JustificacionRepository;
import com.assistsys.repositories.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JustificacionServiceImpl implements JustificacionService {

    @Autowired
    private JustificacionRepository repository;

    @Autowired
    private UsuarioRepository usuarioRepository;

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

    @Override
    public List<Justificacion> listarPorEmpleado(Integer empleadoId) {
        return repository.findByEmpleadoId(empleadoId);
    }

    @Override
    public List<Justificacion> listarPendientes() {
        return repository.findByEstado(EstadoJustificacion.PENDIENTE);
    }

    @Override
    public Justificacion aprobar(Integer id, Integer adminId) {
        Justificacion justificacion = buscarPorId(id);
        Usuario admin = usuarioRepository.findById(adminId)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        justificacion.setEstado(EstadoJustificacion.APROBADO);
        justificacion.setRevisadoPor(admin);
        return repository.save(justificacion);
    }

    @Override
    public Justificacion rechazar(Integer id, Integer adminId) {
        Justificacion justificacion = buscarPorId(id);
        Usuario admin = usuarioRepository.findById(adminId)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        justificacion.setEstado(EstadoJustificacion.RECHAZADO);
        justificacion.setRevisadoPor(admin);
        return repository.save(justificacion);
    }

}
