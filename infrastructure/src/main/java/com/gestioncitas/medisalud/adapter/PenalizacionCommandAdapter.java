package com.gestioncitas.medisalud.adapter;

import com.gestioncitas.medisalud.domain.model.Penalizacion;
import com.gestioncitas.medisalud.domain.port.PenalizacionCommandPort;
import com.gestioncitas.medisalud.entity.PenalizacionEntity;
import com.gestioncitas.medisalud.repository.PenalizacionRepository;
import org.springframework.stereotype.Component;

@Component
public class PenalizacionCommandAdapter implements PenalizacionCommandPort {
    
    private final PenalizacionRepository penalizacionRepository;
    
    public PenalizacionCommandAdapter(PenalizacionRepository penalizacionRepository) {
        this.penalizacionRepository = penalizacionRepository;
    }
    
    @Override
    public Penalizacion crear(Penalizacion penalizacion) {
        PenalizacionEntity entity = new PenalizacionEntity(
            penalizacion.getPacienteId(),
            penalizacion.getFechaRegistro(),
            penalizacion.getFechaHoraCitaOriginal()
        );
        PenalizacionEntity saved = penalizacionRepository.save(entity);
        return toDomain(saved);
    }
    
    private Penalizacion toDomain(PenalizacionEntity entity) {
        Penalizacion penalizacion = new Penalizacion(
            entity.getPacienteId(),
            entity.getFechaRegistro(),
            entity.getFechaHoraCitaOriginal()
        );
        return penalizacion;
    }
}