package com.gestioncitas.medisalud.domain.model;

import java.time.LocalDateTime;

public class Penalizacion extends BaseEntity {
    
    private Long pacienteId;
    private LocalDateTime fechaRegistro;
    private LocalDateTime fechaHoraCitaOriginal;
    private String estado;
    
    public Penalizacion() {
        this.estado = "ACTIVA";
    }
    
    public Penalizacion(Long pacienteId, LocalDateTime fechaRegistro, LocalDateTime fechaHoraCitaOriginal) {
        super();
        this.pacienteId = pacienteId;
        this.fechaRegistro = fechaRegistro;
        this.fechaHoraCitaOriginal = fechaHoraCitaOriginal;
        this.estado = "ACTIVA";
    }
    
    public Long getPacienteId() { return pacienteId; }
    public void setPacienteId(Long pacienteId) { this.pacienteId = pacienteId; }
    
    public LocalDateTime getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(LocalDateTime fechaRegistro) { this.fechaRegistro = fechaRegistro; }
    
    public LocalDateTime getFechaHoraCitaOriginal() { return fechaHoraCitaOriginal; }
    public void setFechaHoraCitaOriginal(LocalDateTime fechaHoraCitaOriginal) { this.fechaHoraCitaOriginal = fechaHoraCitaOriginal; }
    
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    
    
    public boolean esReciente() {
        LocalDateTime hace30Dias = LocalDateTime.now().minusDays(30);
        return fechaRegistro.isAfter(hace30Dias) && estado.equals("ACTIVA");
    }
}