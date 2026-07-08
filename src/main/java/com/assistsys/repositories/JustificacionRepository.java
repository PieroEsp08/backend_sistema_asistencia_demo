package com.assistsys.repositories;

import com.assistsys.enums.EstadoJustificacion;
import com.assistsys.models.Justificacion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JustificacionRepository extends JpaRepository<Justificacion,Integer> {

    // Trae todas las justificaciones de un empleado (vista del empleado)
    List<Justificacion> findByEmpleadoId(Integer empleadoId);

    // Trae todas las justificaciones pendientes (vista del admin)
    List<Justificacion> findByEstado(EstadoJustificacion estado);

}
