package com.gestioncitas.medisalud.application.dto.command;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;


public class CitaCreateCommand {
    
    @NotNull(message = "El paciente es obligatorio")
    private Long pacienteId;
    
    @NotNull(message = "El médico es obligatorio")
    private Long medicoId;
    
    @NotNull(message = "La fecha y hora son obligatorias")
    private LocalDateTime fechaHora;
    
    private String observaciones;
    
    public Long getPacienteId() { return pacienteId; }
    public void setPacienteId(Long pacienteId) { this.pacienteId = pacienteId; }
    
    public Long getMedicoId() { return medicoId; }
    public void setMedicoId(Long medicoId) { this.medicoId = medicoId; }
    
    public LocalDateTime getFechaHora() { return fechaHora; }
    public void setFechaHora(LocalDateTime fechaHora) { this.fechaHora = fechaHora; }
    
    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }
}