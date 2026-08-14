package com.sgcm.model;

public class Disponibilidad {
    private int id;
    private int medicoId;
    private String fecha;
    private String horaInicio;
    private String horaFin;

    public Disponibilidad() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getMedicoId() { return medicoId; }
    public void setMedicoId(int medicoId) { this.medicoId = medicoId; }
    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }
    public String getHoraInicio() { return horaInicio; }
    public void setHoraInicio(String horaInicio) { this.horaInicio = horaInicio; }
    public String getHoraFin() { return horaFin; }
    public void setHoraFin(String horaFin) { this.horaFin = horaFin; }
}
