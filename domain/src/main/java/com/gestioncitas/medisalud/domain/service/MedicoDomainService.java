package com.gestioncitas.medisalud.domain.service;

import com.gestioncitas.medisalud.domain.model.Medico;
import java.util.List;


public interface MedicoDomainService {
    
    Medico registrar(Medico medico);
    Medico actualizar(Medico medico);
    void eliminar(Long id);
    Medico obtenerPorId(Long id);
    List<Medico> listarTodos();
}