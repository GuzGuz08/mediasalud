package com.gestioncitas.medisalud.domain.port;

import com.gestioncitas.medisalud.domain.model.Penalizacion;
public interface PenalizacionCommandPort {
    
    Penalizacion crear(Penalizacion penalizacion);
}