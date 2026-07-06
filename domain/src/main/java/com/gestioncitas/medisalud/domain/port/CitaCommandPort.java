package com.gestioncitas.medisalud.domain.port;

import com.gestioncitas.medisalud.domain.model.Cita;
public interface CitaCommandPort {
    
    Cita create(Cita cita);
    
    Cita update(Cita cita);
    
    boolean deleteById(Long id);
}