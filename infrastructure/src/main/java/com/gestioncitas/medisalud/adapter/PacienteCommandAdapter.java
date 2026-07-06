package com.gestioncitas.medisalud.adapter;

import com.gestioncitas.medisalud.domain.model.Paciente;
import com.gestioncitas.medisalud.domain.port.PacienteCommandPort;
import com.gestioncitas.medisalud.entity.PacienteEntity;
import com.gestioncitas.medisalud.repository.PacienteRepository;
import org.springframework.stereotype.Component;


@Component
public class PacienteCommandAdapter implements PacienteCommandPort {
    
    private final PacienteRepository pacienteRepository;
    
    public PacienteCommandAdapter(PacienteRepository pacienteRepository) {
        this.pacienteRepository = pacienteRepository;
    }
    
    @Override
    public Paciente create(Paciente paciente) {
        PacienteEntity entity = toEntity(paciente);
        PacienteEntity saved = pacienteRepository.save(entity);
        return toDomain(saved);
    }
    
    @Override
    public Paciente update(Paciente paciente) {
        PacienteEntity entity = toEntity(paciente);
        PacienteEntity updated = pacienteRepository.save(entity);
        return toDomain(updated);
    }
    
    @Override
    public void deleteById(Long id) {
        pacienteRepository.deleteById(id);
    }
    
    private PacienteEntity toEntity(Paciente paciente) {
        PacienteEntity entity = new PacienteEntity();
        entity.setId(paciente.getId());
        entity.setNombreCompleto(paciente.getNombreCompleto());
        entity.setDocumentoIdentidad(paciente.getDocumentoIdentidad());
        entity.setTelefono(paciente.getTelefono());
        entity.setEmail(paciente.getEmail());
        entity.setFechaNacimiento(paciente.getFechaNacimiento());
        return entity;
    }
    
    private Paciente toDomain(PacienteEntity entity) {
        Paciente paciente = new Paciente();
        paciente.setId(entity.getId());
        paciente.setNombreCompleto(entity.getNombreCompleto());
        paciente.setDocumentoIdentidad(entity.getDocumentoIdentidad());
        paciente.setTelefono(entity.getTelefono());
        paciente.setEmail(entity.getEmail());
        paciente.setFechaNacimiento(entity.getFechaNacimiento());
        return paciente;
    }
}