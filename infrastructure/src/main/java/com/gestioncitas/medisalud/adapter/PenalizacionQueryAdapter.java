package com.gestioncitas.medisalud.adapter;

import com.gestioncitas.medisalud.domain.model.Penalizacion;
import com.gestioncitas.medisalud.domain.port.PenalizacionQueryPort;
import com.gestioncitas.medisalud.entity.PenalizacionEntity;
import com.gestioncitas.medisalud.repository.PenalizacionRepository;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class PenalizacionQueryAdapter implements PenalizacionQueryPort {
    
    private final PenalizacionRepository penalizacionRepository;
    
    public PenalizacionQueryAdapter(PenalizacionRepository penalizacionRepository) {
        this.penalizacionRepository = penalizacionRepository;
    }
    
    @Override
    public List<Penalizacion> findByPacienteId(Long pacienteId) {
        List<PenalizacionEntity> entities = penalizacionRepository.findByPacienteId(pacienteId);
        return entities.stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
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