package com.gestioncitas.medisalud.domain.port;

import com.gestioncitas.medisalud.domain.model.Medico;
import java.util.List;
import java.util.Optional;

public interface MedicoQueryPort {
    Optional<Medico> findById(Long id);
    List<Medico> findAll();
    Optional<Medico> findByEmail(String email);
    boolean existsByEmail(String email);
}