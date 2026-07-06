package com.gestioncitas.medisalud.domain.port;

import com.gestioncitas.medisalud.domain.model.Penalizacion;
import java.util.List;

public interface PenalizacionQueryPort {
    
    List<Penalizacion> findByPacienteId(Long pacienteId);
}