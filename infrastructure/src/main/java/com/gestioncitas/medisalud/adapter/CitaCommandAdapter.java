package com.gestioncitas.medisalud.adapter;

import com.gestioncitas.medisalud.domain.model.Cita;
import com.gestioncitas.medisalud.domain.port.CitaCommandPort;
import com.gestioncitas.medisalud.entity.CitaEntity;
import com.gestioncitas.medisalud.repository.CitaRepository;
import org.springframework.stereotype.Component;


@Component
public class CitaCommandAdapter implements CitaCommandPort {
    
    private final CitaRepository citaRepository;
    
    public CitaCommandAdapter(CitaRepository citaRepository) {
        this.citaRepository = citaRepository;
    }
    
    @Override
    public Cita create(Cita cita) {
        CitaEntity entity = toEntity(cita);
        CitaEntity saved = citaRepository.save(entity);
        return toDomain(saved);
    }
    
    @Override
    public Cita update(Cita cita) {
        CitaEntity entity = toEntity(cita);
        CitaEntity saved = citaRepository.save(entity);
        return toDomain(saved);
    }
    
    @Override
    public boolean deleteById(Long id) {
        if (citaRepository.existsById(id)) {
            citaRepository.deleteById(id);
            return true;
        }
        return false;
    }
    
    private CitaEntity toEntity(Cita cita) {
        return new CitaEntity(
                cita.getId(),
                cita.getPacienteId(),
                cita.getMedicoId(),
                cita.getFechaHora(),
                cita.getEstado(),
                cita.getObservaciones(),
                cita.getFechaCancelacion()
        );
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