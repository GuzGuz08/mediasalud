package com.gestioncitas.medisalud.adapter;

import com.gestioncitas.medisalud.domain.model.Paciente;
import com.gestioncitas.medisalud.domain.port.PacienteQueryPort;
import com.gestioncitas.medisalud.entity.PacienteEntity;
import com.gestioncitas.medisalud.repository.PacienteRepository;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


@Component
public class PacienteQueryAdapter implements PacienteQueryPort {
    
    private final PacienteRepository pacienteRepository;
    
    public PacienteQueryAdapter(PacienteRepository pacienteRepository) {
        this.pacienteRepository = pacienteRepository;
    }
    
    @Override
    public Optional<Paciente> findById(Long id) {
        return pacienteRepository.findById(id).map(this::toDomain);
    }
    
    @Override
    public List<Paciente> findAll() {
        return pacienteRepository.findAll().stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
    }
    
    @Override
    public Optional<Paciente> findByDocumento(String documento) {
        return pacienteRepository.findByDocumentoIdentidad(documento).map(this::toDomain);
    }
    
    @Override
    public boolean existsByDocumento(String documento) {
        return pacienteRepository.existsByDocumentoIdentidad(documento);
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