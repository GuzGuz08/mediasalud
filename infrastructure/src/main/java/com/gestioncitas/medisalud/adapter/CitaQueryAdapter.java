package com.gestioncitas.medisalud.adapter;

import com.gestioncitas.medisalud.domain.model.Cita;
import com.gestioncitas.medisalud.domain.model.EstadoCita;
import com.gestioncitas.medisalud.domain.port.CitaQueryPort;
import com.gestioncitas.medisalud.entity.CitaEntity;
import com.gestioncitas.medisalud.repository.CitaRepository;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


@Component
public class CitaQueryAdapter implements CitaQueryPort {
    
    private final CitaRepository citaRepository;
    
    public CitaQueryAdapter(CitaRepository citaRepository) {
        this.citaRepository = citaRepository;
    }
    
    @Override
    public Optional<Cita> findById(Long id) {
        return citaRepository.findById(id).map(this::toDomain);
    }
    
    @Override
    public List<Cita> findAll() {
        return citaRepository.findAll().stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<Cita> findByPacienteId(Long pacienteId) {
        return citaRepository.findByPacienteId(pacienteId).stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<Cita> findByMedicoId(Long medicoId) {
        return citaRepository.findByMedicoId(medicoId).stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<Cita> findByEstado(String estado) {
        return citaRepository.findByEstado(estado).stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
    }
    
    private Cita toDomain(CitaEntity entity) {
        Cita cita = new Cita(
                entity.getId(),
                entity.getPacienteId(),
                entity.getMedicoId(),
                entity.getFechaHora(),
                entity.getEstado(),
                entity.getObservaciones()
        );
        cita.setFechaCancelacion(entity.getFechaCancelacion());
        return cita;
    }
}