package com.gestioncitas.medisalud.application.service;

import com.gestioncitas.medisalud.application.dto.command.PacienteCreateCommand;
import com.gestioncitas.medisalud.application.dto.command.PacienteUpdateCommand;
import com.gestioncitas.medisalud.domain.model.Paciente;
import com.gestioncitas.medisalud.domain.service.PacienteDomainService;
import org.springframework.stereotype.Service;


@Service
public class PacienteApplicationService {
    
    private final PacienteDomainService pacienteDomainService;
    
    public PacienteApplicationService(PacienteDomainService pacienteDomainService) {
        this.pacienteDomainService = pacienteDomainService;
    }
    
    
    public Paciente registrar(PacienteCreateCommand command) {

        Paciente paciente = new Paciente();
        paciente.setNombreCompleto(command.getNombreCompleto());
        paciente.setDocumentoIdentidad(command.getDocumentoIdentidad());
        paciente.setTelefono(command.getTelefono());
        paciente.setEmail(command.getEmail());
        paciente.setFechaNacimiento(command.getFechaNacimiento());

        paciente.validar();

        return pacienteDomainService.registrar(paciente);
    }
    
    
    public Paciente actualizar(Long id, PacienteUpdateCommand command) {

        Paciente paciente = pacienteDomainService.obtenerPorId(id);

        paciente.setNombreCompleto(command.getNombreCompleto());
        paciente.setTelefono(command.getTelefono());
        paciente.setEmail(command.getEmail());
        paciente.setFechaNacimiento(command.getFechaNacimiento());

        paciente.validar();

        return pacienteDomainService.actualizar(paciente);
    }
    
    
    public void eliminar(Long id) {
        pacienteDomainService.eliminar(id);
    }
    
    
    public Paciente obtenerPorId(Long id) {
        return pacienteDomainService.obtenerPorId(id);
    }
    
    
    public java.util.List<Paciente> listarTodos() {
        return pacienteDomainService.listarTodos();
    }
}