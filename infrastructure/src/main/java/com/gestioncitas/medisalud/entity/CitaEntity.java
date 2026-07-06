package com.gestioncitas.medisalud.entity;

import com.gestioncitas.medisalud.domain.model.EstadoCita;
import jakarta.persistence.*;
import java.time.LocalDateTime;


@Entity
@Table(name = "citas")
public class CitaEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "paciente_id", nullable = false)
    private Long pacienteId;
    
    @Column(name = "medico_id", nullable = false)
    private Long medicoId;
    
    @Column(name = "fecha_hora", nullable = false)
    private LocalDateTime fechaHora;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false, length = 20)
    private EstadoCita estado;
    
    @Column(name = "observaciones", length = 500)
    private String observaciones;
    
    @Column(name = "fecha_cancelacion")
    private LocalDateTime fechaCancelacion;  // RF-05
    
    public CitaEntity() {}
    
    public CitaEntity(Long id, Long pacienteId, Long medicoId, LocalDateTime fechaHora, 
                      EstadoCita estado, String observaciones, LocalDateTime fechaCancelacion) {
        this.id = id;
        this.pacienteId = pacienteId;
        this.medicoId = medicoId;
        this.fechaHora = fechaHora;
        this.estado = estado != null ? estado : EstadoCita.PROGRAMADA;
        this.observaciones = observaciones;
        this.fechaCancelacion = fechaCancelacion;
    }

    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public Long getPacienteId() { return pacienteId; }
    public void setPacienteId(Long pacienteId) { this.pacienteId = pacienteId; }
    
    public Long getMedicoId() { return medicoId; }
    public void setMedicoId(Long medicoId) { this.medicoId = medicoId; }
    
    public LocalDateTime getFechaHora() { return fechaHora; }
    public void setFechaHora(LocalDateTime fechaHora) { this.fechaHora = fechaHora; }
    
    public EstadoCita getEstado() { return estado; }
    public void setEstado(EstadoCita estado) { this.estado = estado; }
    
    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }
    
    public LocalDateTime getFechaCancelacion() { return fechaCancelacion; }
    public void setFechaCancelacion(LocalDateTime fechaCancelacion) { this.fechaCancelacion = fechaCancelacion; }
}