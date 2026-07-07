package com.assistsys.repositories;

import com.assistsys.models.Empleado;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmpleadoRepository extends JpaRepository<Empleado, Integer> {

    // Cuenta todos los empleados activos
    long countByActivoTrue();

}
