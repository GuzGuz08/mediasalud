package com.gestioncitas.medisalud.application.service;

import com.gestioncitas.medisalud.application.dto.command.MedicoCreateCommand;
import com.gestioncitas.medisalud.application.dto.command.MedicoUpdateCommand;
import com.gestioncitas.medisalud.domain.model.Medico;
import com.gestioncitas.medisalud.domain.service.MedicoDomainService;
import org.springframework.stereotype.Service;


@Service
public class MedicoApplicationService {
    
    private final MedicoDomainService medicoDomainService;
    
    public MedicoApplicationService(MedicoDomainService medicoDomainService) {
        this.medicoDomainService = medicoDomainService;
    }
    
    
    public Medico registrar(MedicoCreateCommand command) {

        Medico medico = new Medico();
        medico.setNombreCompleto(command.getNombreCompleto());
        medico.setEspecialidad(command.getEspecialidad());
        medico.setTelefono(command.getTelefono());
        medico.setEmail(command.getEmail());

        medico.validar();

        return medicoDomainService.registrar(medico);
    }
    
    
    public Medico actualizar(Long id, MedicoUpdateCommand command) {

        Medico medico = medicoDomainService.obtenerPorId(id);

        medico.setNombreCompleto(command.getNombreCompleto());
        medico.setEspecialidad(command.getEspecialidad());
        medico.setTelefono(command.getTelefono());
        medico.setEmail(command.getEmail());

        medico.validar();

        return medicoDomainService.actualizar(medico);
    }
    
    
    public void eliminar(Long id) {
        medicoDomainService.eliminar(id);
    }
    
    
    public Medico obtenerPorId(Long id) {
        return medicoDomainService.obtenerPorId(id);
    }
    
    
    public java.util.List<Medico> listarTodos() {
        return medicoDomainService.listarTodos();
    }
}