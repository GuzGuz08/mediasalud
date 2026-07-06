package com.gestioncitas.medisalud.application.dto.query;

import java.time.LocalDateTime;


public class DisponibilidadQuery {
    
    private Long medicoId;
    
    private LocalDateTime fechaInicio;
    
    private LocalDateTime fechaFin;
    
    public Long getMedicoId() { return medicoId; }
    public void setMedicoId(Long medicoId) { this.medicoId = medicoId; }
    
    public LocalDateTime getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(LocalDateTime fechaInicio) { this.fechaInicio = fechaInicio; }
    
    public LocalDateTime getFechaFin() { return fechaFin; }
    public void setFechaFin(LocalDateTime fechaFin) { this.fechaFin = fechaFin; }
}