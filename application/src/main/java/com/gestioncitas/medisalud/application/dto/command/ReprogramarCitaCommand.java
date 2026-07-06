package com.gestioncitas.medisalud.application.dto.command;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;


public class ReprogramarCitaCommand {
    
    @NotNull(message = "El paciente es obligatorio")
    private Long pacienteId;
    
    @NotNull(message = "El médico es obligatorio")
    private Long medicoId;
    
    @NotNull(message = "La nueva fecha y hora son obligatorias")
    private LocalDateTime nuevaFechaHora;
    
    private String nuevasObservaciones;
    
    public Long getPacienteId() { return pacienteId; }
    public void setPacienteId(Long pacienteId) { this.pacienteId = pacienteId; }
    
    public Long getMedicoId() { return medicoId; }
    public void setMedicoId(Long medicoId) { this.medicoId = medicoId; }
    
    public LocalDateTime getNuevaFechaHora() { return nuevaFechaHora; }
    public void setNuevaFechaHora(LocalDateTime nuevaFechaHora) { this.nuevaFechaHora = nuevaFechaHora; }
    
    public String getNuevasObservaciones() { return nuevasObservaciones; }
    public void setNuevasObservaciones(String nuevasObservaciones) { this.nuevasObservaciones = nuevasObservaciones; }
}