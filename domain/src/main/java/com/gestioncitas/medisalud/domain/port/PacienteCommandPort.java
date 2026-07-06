package com.gestioncitas.medisalud.domain.port;

import com.gestioncitas.medisalud.domain.model.Paciente;
public interface PacienteCommandPort {
    Paciente create(Paciente paciente);
    Paciente update(Paciente paciente);
    void deleteById(Long id);
}