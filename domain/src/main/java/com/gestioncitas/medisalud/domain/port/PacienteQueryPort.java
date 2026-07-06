package com.gestioncitas.medisalud.domain.port;

import com.gestioncitas.medisalud.domain.model.Paciente;
import java.util.List;
import java.util.Optional;

public interface PacienteQueryPort {
    Optional<Paciente> findById(Long id);
    List<Paciente> findAll();
    Optional<Paciente> findByDocumento(String documento);
    boolean existsByDocumento(String documento);
}