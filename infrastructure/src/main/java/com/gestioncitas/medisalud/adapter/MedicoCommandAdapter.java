package com.gestioncitas.medisalud.adapter;

import com.gestioncitas.medisalud.domain.model.Medico;
import com.gestioncitas.medisalud.domain.port.MedicoCommandPort;
import com.gestioncitas.medisalud.entity.MedicoEntity;
import com.gestioncitas.medisalud.repository.MedicoRepository;
import org.springframework.stereotype.Component;


@Component
public class MedicoCommandAdapter implements MedicoCommandPort {
    
    private final MedicoRepository medicoRepository;
    
    public MedicoCommandAdapter(MedicoRepository medicoRepository) {
        this.medicoRepository = medicoRepository;
    }
    
    @Override
    public Medico create(Medico medico) {
        MedicoEntity entity = toEntity(medico);
        MedicoEntity saved = medicoRepository.save(entity);
        return toDomain(saved);
    }
    
    @Override
    public Medico update(Medico medico) {
        MedicoEntity entity = toEntity(medico);
        MedicoEntity updated = medicoRepository.save(entity);
        return toDomain(updated);
    }
    
    @Override
    public void deleteById(Long id) {
        medicoRepository.deleteById(id);
    }
    
    private MedicoEntity toEntity(Medico medico) {
        MedicoEntity entity = new MedicoEntity();
        entity.setId(medico.getId());
        entity.setNombreCompleto(medico.getNombreCompleto());
        entity.setEspecialidad(medico.getEspecialidad());
        entity.setTelefono(medico.getTelefono());
        entity.setEmail(medico.getEmail());
        return entity;
    }
    
    private Medico toDomain(MedicoEntity entity) {
        Medico medico = new Medico();
        medico.setId(entity.getId());
        medico.setNombreCompleto(entity.getNombreCompleto());
        medico.setEspecialidad(entity.getEspecialidad());
        medico.setTelefono(entity.getTelefono());
        medico.setEmail(entity.getEmail());
        return medico;
    }
}