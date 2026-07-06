package com.gestioncitas.medisalud.domain.service;

import com.gestioncitas.medisalud.domain.model.FranjaDisponible;
import java.time.LocalDateTime;
import java.util.List;


public interface DisponibilidadDomainService {
    
    
    List<FranjaDisponible> obtenerDisponibles(Long medicoId, LocalDateTime fechaInicio, LocalDateTime fechaFin);
}