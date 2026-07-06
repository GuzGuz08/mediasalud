package com.gestioncitas.medisalud.application.handler;

import com.gestioncitas.medisalud.application.dto.MedicoResponse;
import com.gestioncitas.medisalud.application.dto.command.MedicoCreateCommand;
import com.gestioncitas.medisalud.application.dto.command.MedicoUpdateCommand;
import com.gestioncitas.medisalud.application.service.MedicoApplicationService;
import com.gestioncitas.medisalud.domain.model.Medico;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.stream.Collectors;


@Component
public class MedicoHandler {
    
    private final MedicoApplicationService medicoApplicationService;
    
    public MedicoHandler(MedicoApplicationService medicoApplicationService) {
        this.medicoApplicationService = medicoApplicationService;
    }
    
    
    public MedicoResponse registrar(MedicoCreateCommand command) {

        Medico medico = medicoApplicationService.registrar(command);
        return toResponse(medico);
    }
    
    
    public MedicoResponse actualizar(Long id, MedicoUpdateCommand command) {
        Medico medico = medicoApplicationService.actualizar(id, command);
        return toResponse(medico);
    }
    
    
    public void eliminar(Long id) {
        medicoApplicationService.eliminar(id);
    }
    
    
    public MedicoResponse obtenerPorId(Long id) {
        Medico medico = medicoApplicationService.obtenerPorId(id);
        return toResponse(medico);
    }
    
    
    public List<MedicoResponse> listarTodos() {
        return medicoApplicationService.listarTodos().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }
    
    
    private MedicoResponse toResponse(Medico medico) {
        MedicoResponse response = new MedicoResponse();
        response.setId(medico.getId());
        response.setNombreCompleto(medico.getNombreCompleto());
        response.setEspecialidad(medico.getEspecialidad());
        response.setTelefono(medico.getTelefono());
        response.setEmail(medico.getEmail());
        return response;
    }
}