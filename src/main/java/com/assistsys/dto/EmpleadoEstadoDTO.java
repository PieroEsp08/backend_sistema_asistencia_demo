package com.assistsys.dto;

import com.assistsys.enums.EstadoAsistencia;

import java.time.LocalTime;

public class EmpleadoEstadoDTO {

    private Integer id;
    private String nombre;
    private String area;
    private String cargo;
    private EstadoAsistencia estadoHoy;
    private LocalTime horaEntrada;
    private LocalTime horaSalida;

    public EmpleadoEstadoDTO(Integer id, String nombre, String area, String cargo,
                             EstadoAsistencia estadoHoy, LocalTime horaEntrada, LocalTime horaSalida) {
        this.id = id;
        this.nombre = nombre;
        this.area = area;
        this.cargo = cargo;
        this.estadoHoy = estadoHoy;
        this.horaEntrada = horaEntrada;
        this.horaSalida = horaSalida;
    }

    public Integer getId() { return id; }
    public String getNombre() { return nombre; }
    public String getArea() { return area; }
    public String getCargo() { return cargo; }
    public EstadoAsistencia getEstadoHoy() { return estadoHoy; }
    public LocalTime getHoraEntrada() { return horaEntrada; }
    public LocalTime getHoraSalida() { return horaSalida; }

}
