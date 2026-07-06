package com.gestioncitas.medisalud.domain.service;

import com.gestioncitas.medisalud.domain.model.Paciente;
import java.util.List;


public interface PacienteDomainService {
    
    Paciente registrar(Paciente paciente);
    Paciente actualizar(Paciente paciente);
    void eliminar(Long id);
    Paciente obtenerPorId(Long id);
    List<Paciente> listarTodos();
}