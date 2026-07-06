package com.gestioncitas.medisalud.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "penalizaciones")
public class PenalizacionEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "paciente_id", nullable = false)
    private Long pacienteId;
    
    @Column(name = "fecha_registro", nullable = false)
    private LocalDateTime fechaRegistro;
    
    @Column(name = "fecha_hora_cita_original", nullable = false)
    private LocalDateTime fechaHoraCitaOriginal;
    
    @Column(name = "estado", nullable = false)
    private String estado;
    
    public PenalizacionEntity() {
        this.estado = "ACTIVA";
    }
    
    public PenalizacionEntity(Long pacienteId, LocalDateTime fechaRegistro, 
                              LocalDateTime fechaHoraCitaOriginal) {
        this();
        this.pacienteId = pacienteId;
        this.fechaRegistro = fechaRegistro;
        this.fechaHoraCitaOriginal = fechaHoraCitaOriginal;
    }
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public Long getPacienteId() { return pacienteId; }
    public void setPacienteId(Long pacienteId) { this.pacienteId = pacienteId; }
    
    public LocalDateTime getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(LocalDateTime fechaRegistro) { this.fechaRegistro = fechaRegistro; }
    
    public LocalDateTime getFechaHoraCitaOriginal() { return fechaHoraCitaOriginal; }
    public void setFechaHoraCitaOriginal(LocalDateTime fechaHoraCitaOriginal) { 
        this.fechaHoraCitaOriginal = fechaHoraCitaOriginal; 
    }
    
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}