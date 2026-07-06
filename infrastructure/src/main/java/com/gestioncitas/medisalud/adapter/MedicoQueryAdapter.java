package com.gestioncitas.medisalud.adapter;

import com.gestioncitas.medisalud.domain.model.Medico;
import com.gestioncitas.medisalud.domain.port.MedicoQueryPort;
import com.gestioncitas.medisalud.entity.MedicoEntity;
import com.gestioncitas.medisalud.repository.MedicoRepository;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


@Component
public class MedicoQueryAdapter implements MedicoQueryPort {
    
    private final MedicoRepository medicoRepository;
    
    public MedicoQueryAdapter(MedicoRepository medicoRepository) {
        this.medicoRepository = medicoRepository;
    }
    
    @Override
    public Optional<Medico> findById(Long id) {
        return medicoRepository.findById(id).map(this::toDomain);
    }
    
    @Override
    public List<Medico> findAll() {
        return medicoRepository.findAll().stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
    }
    
    @Override
    public Optional<Medico> findByEmail(String email) {
        return medicoRepository.findByEmail(email).map(this::toDomain);
    }
    
    @Override
    public boolean existsByEmail(String email) {
        return medicoRepository.existsByEmail(email);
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