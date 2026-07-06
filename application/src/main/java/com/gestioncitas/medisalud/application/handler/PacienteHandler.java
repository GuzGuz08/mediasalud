package com.gestioncitas.medisalud.application.handler;

import com.gestioncitas.medisalud.application.dto.PacienteResponse;
import com.gestioncitas.medisalud.application.dto.command.PacienteCreateCommand;
import com.gestioncitas.medisalud.application.dto.command.PacienteUpdateCommand;
import com.gestioncitas.medisalud.application.service.PacienteApplicationService;
import com.gestioncitas.medisalud.domain.model.Paciente;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.stream.Collectors;


@Component
public class PacienteHandler {
    
    private final PacienteApplicationService pacienteApplicationService;
    
    public PacienteHandler(PacienteApplicationService pacienteApplicationService) {
        this.pacienteApplicationService = pacienteApplicationService;
    }
    
    
    public PacienteResponse registrar(PacienteCreateCommand command) {

        Paciente paciente = pacienteApplicationService.registrar(command);
        return toResponse(paciente);
    }
    
    
    public PacienteResponse actualizar(Long id, PacienteUpdateCommand command) {
        Paciente paciente = pacienteApplicationService.actualizar(id, command);
        return toResponse(paciente);
    }
    
    
    public void eliminar(Long id) {
        pacienteApplicationService.eliminar(id);
    }
    
    
    public PacienteResponse obtenerPorId(Long id) {
        Paciente paciente = pacienteApplicationService.obtenerPorId(id);
        return toResponse(paciente);
    }
    
    
    public List<PacienteResponse> listarTodos() {
        return pacienteApplicationService.listarTodos().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }
    
    
    private PacienteResponse toResponse(Paciente paciente) {
        PacienteResponse response = new PacienteResponse();
        response.setId(paciente.getId());
        response.setNombreCompleto(paciente.getNombreCompleto());
        response.setDocumentoIdentidad(paciente.getDocumentoIdentidad());
        response.setTelefono(paciente.getTelefono());
        response.setEmail(paciente.getEmail());
        response.setFechaNacimiento(paciente.getFechaNacimiento());
        return response;
    }
}