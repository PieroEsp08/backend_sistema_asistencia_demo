package com.assistsys.repositories;

import com.assistsys.enums.EstadoAsistencia;
import com.assistsys.models.Empleado;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface EmpleadoRepository extends JpaRepository<Empleado, Integer> {

    // Cuenta todos los empleados activos
    long countByActivoTrue();

    // Lista todos los empleados activos
    List<Empleado> findByActivoTrue();

    // Filtra empleados activos por área
    List<Empleado> findByAreaAndActivoTrue(String area);

    // Filtra empleados activos por estado del día
    @Query("SELECT e FROM Empleado e " +
            "JOIN Asistencia a ON a.empleado.id = e.id " +
            "WHERE e.activo = true " +
            "AND a.fecha = :fecha " +
            "AND a.estado = :estado")
    List<Empleado> findByEstadoHoy(
            @Param("fecha") LocalDate fecha,
            @Param("estado") EstadoAsistencia estado
    );

}
