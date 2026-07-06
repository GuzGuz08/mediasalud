package com.gestioncitas.medisalud.domain.port;

import com.gestioncitas.medisalud.domain.model.Medico;
public interface MedicoCommandPort {
    Medico create(Medico medico);
    Medico update(Medico medico);
    void deleteById(Long id);
}