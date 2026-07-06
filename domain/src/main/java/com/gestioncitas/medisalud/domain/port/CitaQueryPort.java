package com.gestioncitas.medisalud.domain.port;

import com.gestioncitas.medisalud.domain.model.Cita;
import java.util.List;
import java.util.Optional;

public interface CitaQueryPort {
    
    Optional<Cita> findById(Long id);
    
    List<Cita> findAll();
    
    List<Cita> findByPacienteId(Long pacienteId);
    
    List<Cita> findByMedicoId(Long medicoId);
    
    List<Cita> findByEstado(String estado);
}