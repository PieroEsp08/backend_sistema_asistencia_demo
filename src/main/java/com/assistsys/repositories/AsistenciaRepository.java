package com.assistsys.repositories;

import com.assistsys.enums.EstadoAsistencia;
import com.assistsys.models.Asistencia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface AsistenciaRepository extends JpaRepository<Asistencia, Integer> {

    // Verifica si el empleado ya tiene un registro hoy (evita duplicados)
    Optional<Asistencia> findByEmpleadoIdAndFecha(Integer empleadoId, LocalDate fecha);


    // Cuenta los registros por fecha y estado
    long countByFechaAndEstado(LocalDate fecha, EstadoAsistencia estado);

    // Cuenta cuántos empleados asistieron cada día de la semana
    @Query("SELECT a.fecha, COUNT(a) FROM Asistencia a " +
            "WHERE a.fecha BETWEEN :inicio AND :fin " +
            "AND a.estado IN :estados " +
            "GROUP BY a.fecha " +
            "ORDER BY a.fecha ASC")
    List<Object[]> countAsistenciaPorSemana(
            @Param("inicio") LocalDate inicio,
            @Param("fin") LocalDate fin,
            @Param("estados") List<EstadoAsistencia> estados
    );

    // Cuenta cuántos empleados asistieron agrupado por área
    @Query("SELECT e.area, COUNT(a) FROM Asistencia a " +
            "JOIN a.empleado e " +
            "WHERE a.fecha = :fecha " +
            "AND a.estado IN :estados " +
            "GROUP BY e.area")
    List<Object[]> countAsistenciaPorArea(
            @Param("fecha") LocalDate fecha,
            @Param("estados") List<EstadoAsistencia> estados
    );

    // Trae todos los registros de asistencia de una fecha
    List<Asistencia> findByFecha(LocalDate fecha);

    // Trae las últimas 5 entradas del día ordenadas por hora
    @Query("SELECT a FROM Asistencia a " +
            "WHERE a.fecha = :fecha " +
            "AND a.horaEntrada IS NOT NULL " +
            "ORDER BY a.horaEntrada DESC " +
            "LIMIT 5")
    List<Asistencia> findUltimasEntradasHoy(@Param("fecha") LocalDate fecha);

    // Trae los 5 empleados con más tardanzas en el mes actual
    @Query("SELECT a.empleado, COUNT(a) AS total FROM Asistencia a " +
            "WHERE a.estado = :estado " +
            "AND a.fecha >= :inicioMes " +
            "AND a.fecha <= :finMes " +
            "GROUP BY a.empleado " +
            "ORDER BY total DESC " +
            "LIMIT 5")
    List<Object[]> findTop5ConMasTardanzasMes(
            @Param("estado") EstadoAsistencia estado,
            @Param("inicioMes") LocalDate inicioMes,
            @Param("finMes") LocalDate finMes
    );

    // Trae todas las asistencias de un empleado en un rango de fechas (usado en reportes)
    @Query("SELECT a FROM Asistencia a " +
            "WHERE a.empleado.id = :empleadoId " +
            "AND a.fecha BETWEEN :inicio AND :fin")
    List<Asistencia> findByEmpleadoIdAndFechaBetween(
            @Param("empleadoId") Integer empleadoId,
            @Param("inicio") LocalDate inicio,
            @Param("fin") LocalDate fin
    );

    // Trae todas las asistencias en un rango de fechas (usado en reportes generales)
    @Query("SELECT a FROM Asistencia a " +
            "WHERE a.fecha BETWEEN :inicio AND :fin")
    List<Asistencia> findByFechaBetween(
            @Param("inicio") LocalDate inicio,
            @Param("fin") LocalDate fin
    );

}
