package com.gestioncitas.medisalud.application.service;

import com.gestioncitas.medisalud.application.dto.command.CitaCreateCommand;
import com.gestioncitas.medisalud.application.dto.command.CitaUpdateCommand;
import com.gestioncitas.medisalud.application.dto.command.ReprogramarCitaCommand;
import com.gestioncitas.medisalud.domain.model.Cita;
import com.gestioncitas.medisalud.domain.model.EstadoCita;
import com.gestioncitas.medisalud.domain.model.Penalizacion;
import com.gestioncitas.medisalud.domain.port.CitaCommandPort;
import com.gestioncitas.medisalud.domain.port.CitaQueryPort;
import com.gestioncitas.medisalud.domain.port.PacienteQueryPort;
import com.gestioncitas.medisalud.domain.port.PenalizacionCommandPort;
import com.gestioncitas.medisalud.domain.port.PenalizacionQueryPort;
import com.gestioncitas.medisalud.domain.service.CitaDomainService;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CitaApplicationService {
    
    private final CitaDomainService citaDomainService;
    private final CitaQueryPort citaQueryPort;
    private final PacienteQueryPort pacienteQueryPort;
    private final PenalizacionQueryPort penalizacionQueryPort;
    private final PenalizacionCommandPort penalizacionCommandPort;
    
    public CitaApplicationService(CitaDomainService citaDomainService, 
                                  CitaQueryPort citaQueryPort,
                                  PacienteQueryPort pacienteQueryPort,
                                  PenalizacionQueryPort penalizacionQueryPort,
                                  PenalizacionCommandPort penalizacionCommandPort) {
        this.citaDomainService = citaDomainService;
        this.citaQueryPort = citaQueryPort;
        this.pacienteQueryPort = pacienteQueryPort;
        this.penalizacionQueryPort = penalizacionQueryPort;
        this.penalizacionCommandPort = penalizacionCommandPort;
    }
    
    public Cita registrar(CitaCreateCommand command) {
        validarAntiguedadPaciente(command.getPacienteId());
        verificarPenalizacionesPaciente(command.getPacienteId());
        validarNoDuplicidad(command.getMedicoId(), command.getFechaHora());
        validarConflictoPaciente(command.getPacienteId(), command.getMedicoId(), command.getFechaHora());
        
        Cita cita = new Cita();
        cita.setPacienteId(command.getPacienteId());
        cita.setMedicoId(command.getMedicoId());
        cita.setFechaHora(command.getFechaHora());
        cita.setObservaciones(command.getObservaciones());
        
        cita.validar();
        
        return citaDomainService.registrar(cita);
    }
    
    private void validarAntiguedadPaciente(Long pacienteId) {
        var paciente = pacienteQueryPort.findById(pacienteId)
                .orElseThrow(() -> new IllegalArgumentException("Paciente no encontrado con ID: " + pacienteId));
        
        if (paciente.getFechaNacimiento() != null && !paciente.getFechaNacimiento().isBlank()) {
            try {
                java.time.LocalDate fechaNac = java.time.LocalDate.parse(paciente.getFechaNacimiento());
                long edad = java.time.Period.between(fechaNac, java.time.LocalDate.now()).getYears();
                if (edad < 0) {
                    throw new IllegalArgumentException("La fecha de nacimiento no puede ser en el futuro");
                }
            } catch (Exception e) {
                throw new IllegalArgumentException("Formato de fecha de nacimiento inválido. Use YYYY-MM-DD");
            }
        }
    }
    
    private void validarNoDuplicidad(Long medicoId, LocalDateTime fechaHora) {
        
        List<Cita> citasMedico = citaQueryPort.findByMedicoId(medicoId);
        
        LocalTime horaInicio = fechaHora.toLocalTime();
        int minuto = horaInicio.getMinute();
        LocalTime franjaInicio;
        
        if (minuto < 30) {
            franjaInicio = horaInicio.truncatedTo(ChronoUnit.HOURS).withMinute(0);
        } else {
            franjaInicio = horaInicio.truncatedTo(ChronoUnit.HOURS).withMinute(30);
        }
        
        LocalDateTime inicioFranja = LocalDateTime.of(fechaHora.toLocalDate(), franjaInicio);
        LocalDateTime finFranja = inicioFranja.plusMinutes(30);
        
        for (Cita citaExistente : citasMedico) {
            if (citaExistente.getEstado() == EstadoCita.CANCELADA || 
                citaExistente.getEstado() == EstadoCita.FINALIZADA) {
                continue;
            }
            
            LocalDateTime citaInicio = citaExistente.getFechaHora();
            LocalDateTime citaFin = citaInicio.plusMinutes(30);
            
            if (!inicioFranja.isAfter(citaFin.minusSeconds(1)) && 
                !finFranja.isBefore(citaInicio.plusSeconds(1))) {
                throw new IllegalArgumentException(
                    String.format(
                        "El médico ya tiene una cita en el horario %s - %s. " +
                        "Por favor, seleccione otro horario disponible.",
                        inicioFranja.toLocalTime().toString(),
                        finFranja.toLocalTime().toString()
                    )
                );
            }
        }
    }
    
    private void validarConflictoPaciente(Long pacienteId, Long medicoId, LocalDateTime fechaHora) {
        List<Cita> citasPaciente = citaQueryPort.findByPacienteId(pacienteId);
        
        LocalTime horaInicio = fechaHora.toLocalTime();
        int minuto = horaInicio.getMinute();
        LocalTime franjaInicio;
        
        if (minuto < 30) {
            franjaInicio = horaInicio.truncatedTo(ChronoUnit.HOURS).withMinute(0);
        } else {
            franjaInicio = horaInicio.truncatedTo(ChronoUnit.HOURS).withMinute(30);
        }
        
        LocalDateTime inicioFranja = LocalDateTime.of(fechaHora.toLocalDate(), franjaInicio);
        LocalDateTime finFranja = inicioFranja.plusMinutes(30);
        
        for (Cita citaExistente : citasPaciente) {
            if (!citaExistente.getMedicoId().equals(medicoId)) {
                continue;
            }
            
            if (citaExistente.getEstado() == EstadoCita.CANCELADA || 
                citaExistente.getEstado() == EstadoCita.FINALIZADA) {
                continue;
            }
            
            LocalDateTime citaInicio = citaExistente.getFechaHora();
            LocalDateTime citaFin = citaInicio.plusMinutes(30);
            
            if (!inicioFranja.isAfter(citaFin.minusSeconds(1)) && 
                !finFranja.isBefore(citaInicio.plusSeconds(1))) {
                throw new IllegalArgumentException(
                    String.format(
                        "El paciente ya tiene una cita con este médico en el horario %s - %s. " +
                        "Por favor, seleccione otro horario o diferente médico.",
                        inicioFranja.toLocalTime().toString(),
                        finFranja.toLocalTime().toString()
                    )
                );
            }
        }
    }
    
    private void registrarPenalizacion(Long pacienteId, LocalDateTime fechaHoraCita) {
        LocalDateTime ahora = LocalDateTime.now();
        long horasAntelacion = ChronoUnit.HOURS.between(ahora, fechaHoraCita);
        
        if (horasAntelacion < 2) {
            Penalizacion penalizacion = new Penalizacion(pacienteId, ahora, fechaHoraCita);
            penalizacionCommandPort.crear(penalizacion);
        }
    }
    
    private void verificarPenalizacionesPaciente(Long pacienteId) {
        List<Penalizacion> penalizaciones = penalizacionQueryPort.findByPacienteId(pacienteId);
        List<Penalizacion> recientes = penalizaciones.stream()
                .filter(Penalizacion::esReciente)
                .collect(Collectors.toList());
        
        if (recientes.size() >= 3) {
            throw new IllegalArgumentException(
                "El paciente tiene " + recientes.size() + " penalizaciones en los últimos 30 días. " +
                "No puede agendar nuevas citas hasta que transcurran 30 días."
            );
        }
    }
    
    public Cita actualizar(Long id, CitaUpdateCommand command) {
        Cita cita = citaQueryPort.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Cita no encontrada con ID: " + id));
        
        cita.setPacienteId(command.getPacienteId());
        cita.setMedicoId(command.getMedicoId());
        cita.setFechaHora(command.getFechaHora());
        cita.setObservaciones(command.getObservaciones());
        
        cita.validar();
        
        return citaDomainService.actualizar(cita);
    }
    
    public void eliminar(Long id) {
        citaQueryPort.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Cita no encontrada con ID: " + id));
        citaDomainService.eliminar(id);
    }
    
    public Cita obtenerPorId(Long id) {
        return citaQueryPort.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Cita no encontrada con ID: " + id));
    }
    
    public List<Cita> listarTodos() {
        return citaQueryPort.findAll();
    }
    
    public List<Cita> listarPorPaciente(Long pacienteId) {
        return citaQueryPort.findByPacienteId(pacienteId);
    }
    
    public List<Cita> listarPorMedico(Long medicoId) {
        return citaQueryPort.findByMedicoId(medicoId);
    }
    
    public Cita cancelar(Long id) {
        Cita cita = citaQueryPort.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Cita no encontrada con ID: " + id));
        
        registrarPenalizacion(cita.getPacienteId(), cita.getFechaHora());
        
        cita.cancelar();
        return citaDomainService.actualizar(cita);
    }
    
    public Cita finalizar(Long id) {
        Cita cita = citaQueryPort.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Cita no encontrada con ID: " + id));
        cita.finalizar();
        return citaDomainService.actualizar(cita);
    }
    
    public Cita reprogramar(Long id, ReprogramarCitaCommand command) {
        Cita citaOriginal = citaQueryPort.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Cita no encontrada con ID: " + id));
        
        if (citaOriginal.getEstado() != EstadoCita.PROGRAMADA && 
            citaOriginal.getEstado() != EstadoCita.CONFIRMADA) {
            throw new IllegalStateException(
                "Solo se pueden reprogramar citas PROGRAMADAS o CONFIRMADAS. Estado actual: " + citaOriginal.getEstado()
            );
        }
        
        registrarPenalizacion(citaOriginal.getPacienteId(), citaOriginal.getFechaHora());
        citaOriginal.cancelar();
        citaDomainService.actualizar(citaOriginal);
        
        CitaCreateCommand nuevoCommand = new CitaCreateCommand();
        nuevoCommand.setPacienteId(citaOriginal.getPacienteId());
        nuevoCommand.setMedicoId(citaOriginal.getMedicoId());
        nuevoCommand.setFechaHora(command.getNuevaFechaHora());
        nuevoCommand.setObservaciones(
            command.getNuevasObservaciones() != null ? command.getNuevasObservaciones() : citaOriginal.getObservaciones()
        );
        
        validarAntiguedadPaciente(nuevoCommand.getPacienteId());
        validarConflictoPaciente(nuevoCommand.getPacienteId(), nuevoCommand.getMedicoId(), nuevoCommand.getFechaHora());
        validarNoDuplicidad(nuevoCommand.getMedicoId(), nuevoCommand.getFechaHora());
        
        Cita nuevaCita = new Cita();
        nuevaCita.setPacienteId(nuevoCommand.getPacienteId());
        nuevaCita.setMedicoId(nuevoCommand.getMedicoId());
        nuevaCita.setFechaHora(nuevoCommand.getFechaHora());
        nuevaCita.setObservaciones(nuevoCommand.getObservaciones());
        
        nuevaCita.validar();
        
        return citaDomainService.registrar(nuevaCita);
    }
}