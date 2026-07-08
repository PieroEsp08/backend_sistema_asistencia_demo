package com.assistsys.dto;

public class ReporteEmpleadoDTO {

    private String nombre;
    private String area;
    private long diasTrabajados;
    private long tardanzas;
    private long ausencias;
    private double porcentajePuntualidad;

    public ReporteEmpleadoDTO(String nombre, String area, long diasTrabajados,
                              long tardanzas, long ausencias, double porcentajePuntualidad) {
        this.nombre = nombre;
        this.area = area;
        this.diasTrabajados = diasTrabajados;
        this.tardanzas = tardanzas;
        this.ausencias = ausencias;
        this.porcentajePuntualidad = porcentajePuntualidad;
    }

    public String getNombre() { return nombre; }
    public String getArea() { return area; }
    public long getDiasTrabajados() { return diasTrabajados; }
    public long getTardanzas() { return tardanzas; }
    public long getAusencias() { return ausencias; }
    public double getPorcentajePuntualidad() { return porcentajePuntualidad; }
}
