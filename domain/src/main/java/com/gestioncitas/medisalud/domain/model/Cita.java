package com.gestioncitas.medisalud.domain.model;

import java.time.LocalDateTime;
import java.util.Objects;

public class Cita extends BaseEntity {
    
    private Long pacienteId;
    private Long medicoId;
    private LocalDateTime fechaHora;
    private EstadoCita estado;
    private String observaciones;
    private LocalDateTime fechaCancelacion;
    
    public Cita() {
        this.estado = EstadoCita.PROGRAMADA;
    }
    
    public Cita(Long id, Long pacienteId, Long medicoId, LocalDateTime fechaHora, 
                EstadoCita estado, String observaciones) {
        super(id);
        this.pacienteId = pacienteId;
        this.medicoId = medicoId;
        this.fechaHora = fechaHora;
        this.estado = estado != null ? estado : EstadoCita.PROGRAMADA;
        this.observaciones = observaciones;
    }
    

    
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
    

    
    public void validar() {
        if (pacienteId == null) {
            throw new IllegalArgumentException("El paciente es obligatorio");
        }
        if (medicoId == null) {
            throw new IllegalArgumentException("El médico es obligatorio");
        }
        if (fechaHora == null) {
            throw new IllegalArgumentException("La fecha y hora de la cita es obligatoria");
        }
        if (fechaHora.isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("La fecha de la cita no puede ser en el pasado");
        }
        if (estado == null) {
            throw new IllegalArgumentException("El estado de la cita es obligatorio");
        }
        
        HorarioAtencion.validarFranja30Minutos(fechaHora.toLocalTime());
        
        java.time.DayOfWeek dia = fechaHora.getDayOfWeek();
        if (HorarioAtencion.esDiaNoAtencion(dia)) {
            throw new IllegalArgumentException(HorarioAtencion.getMensajeNoAtencion(dia));
        }
        if (!HorarioAtencion.estaEnHorarioAtencion(dia, fechaHora.toLocalTime())) {
            java.time.LocalTime horaInicio = HorarioAtencion.getHoraInicio(dia);
            java.time.LocalTime horaFin = HorarioAtencion.getHoraFin(dia);
            throw new IllegalArgumentException(
                String.format("La cita debe ser en horario de atención (%s de %s a %s)",
                    dia.toString().toLowerCase(),
                    horaInicio.toString(),
                    horaFin.toString())
            );
        }
    }
    
    public void cancelar() {
        if (this.estado != EstadoCita.PROGRAMADA && this.estado != EstadoCita.CONFIRMADA) {
            throw new IllegalStateException("Solo se pueden cancelar citas PROGRAMADAS o CONFIRMADAS");
        }
        this.estado = EstadoCita.CANCELADA;
        this.fechaCancelacion = LocalDateTime.now();
    }
    
    public void confirmar() {
        if (this.estado != EstadoCita.PROGRAMADA) {
            throw new IllegalStateException("Solo se pueden confirmar citas PROGRAMADAS");
        }
        this.estado = EstadoCita.CONFIRMADA;
    }
    
    public void finalizar() {
        if (this.estado != EstadoCita.CONFIRMADA) {
            throw new IllegalStateException("Solo se pueden finalizar citas CONFIRMADAS");
        }
        this.estado = EstadoCita.FINALIZADA;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Cita cita = (Cita) o;
        return pacienteId != null && pacienteId.equals(cita.pacienteId) &&
               medicoId != null && medicoId.equals(cita.medicoId) &&
               fechaHora != null && fechaHora.equals(cita.fechaHora);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), pacienteId, medicoId, fechaHora);
    }
}