package com.gestioncitas.medisalud.application.handler;

import com.gestioncitas.medisalud.application.dto.CitaResponse;
import com.gestioncitas.medisalud.application.dto.command.CitaCreateCommand;
import com.gestioncitas.medisalud.application.dto.command.CitaUpdateCommand;
import com.gestioncitas.medisalud.application.dto.command.ReprogramarCitaCommand;
import com.gestioncitas.medisalud.application.service.CitaApplicationService;
import com.gestioncitas.medisalud.domain.model.Cita;
import org.springframework.stereotype.Component;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class CitaHandler {
    
    private final CitaApplicationService citaApplicationService;
    
    public CitaHandler(CitaApplicationService citaApplicationService) {
        this.citaApplicationService = citaApplicationService;
    }
    
    public CitaResponse registrar(CitaCreateCommand command) {
        Cita cita = citaApplicationService.registrar(command);
        return toResponse(cita);
    }
    
    public CitaResponse actualizar(Long id, CitaUpdateCommand command) {
        Cita cita = citaApplicationService.actualizar(id, command);
        return toResponse(cita);
    }
    
    public void eliminar(Long id) {
        citaApplicationService.eliminar(id);
    }
    
    public CitaResponse obtenerPorId(Long id) {
        Cita cita = citaApplicationService.obtenerPorId(id);
        return toResponse(cita);
    }
    
    public List<CitaResponse> listarTodos() {
        Iterable<Cita> citas = citaApplicationService.listarTodos();
        List<Cita> citaList = new ArrayList<>();
        citas.forEach(citaList::add);
        return citaList.stream().map(this::toResponse).collect(Collectors.toList());
    }
    
    public List<CitaResponse> listarPorPaciente(Long pacienteId) {
        Iterable<Cita> citas = citaApplicationService.listarPorPaciente(pacienteId);
        List<Cita> citaList = new ArrayList<>();
        citas.forEach(citaList::add);
        return citaList.stream().map(this::toResponse).collect(Collectors.toList());
    }
    
    public List<CitaResponse> listarPorMedico(Long medicoId) {
        Iterable<Cita> citas = citaApplicationService.listarPorMedico(medicoId);
        List<Cita> citaList = new ArrayList<>();
        citas.forEach(citaList::add);
        return citaList.stream().map(this::toResponse).collect(Collectors.toList());
    }
    
    public CitaResponse cancelar(Long id) {
        Cita cita = citaApplicationService.cancelar(id);
        return toResponse(cita);
    }
    
    public CitaResponse reprogramar(Long id, ReprogramarCitaCommand command) {
        Cita nuevaCita = citaApplicationService.reprogramar(id, command);
        return toResponse(nuevaCita);
    }
    
    private CitaResponse toResponse(Cita cita) {
        CitaResponse response = new CitaResponse();
        response.setId(cita.getId());
        response.setPacienteId(cita.getPacienteId());
        response.setMedicoId(cita.getMedicoId());
        response.setFechaHora(cita.getFechaHora());
        response.setEstado(cita.getEstado());
        response.setObservaciones(cita.getObservaciones());
        response.setFechaCancelacion(cita.getFechaCancelacion());
        return response;
    }
}