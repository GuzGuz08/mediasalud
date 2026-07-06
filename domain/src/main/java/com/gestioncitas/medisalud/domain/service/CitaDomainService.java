package com.gestioncitas.medisalud.domain.service;

import com.gestioncitas.medisalud.domain.model.Cita;
import java.util.List;


public interface CitaDomainService {
    
    
    Cita registrar(Cita cita);
    
    
    Cita actualizar(Cita cita);
    
    
    void eliminar(Long id);
    
    
    Cita obtenerPorId(Long id);
    
    
    List<Cita> listarTodos();
    
    
    List<Cita> listarPorPaciente(Long pacienteId);
    
    
    List<Cita> listarPorMedico(Long medicoId);
    
    
    Cita cancelar(Long id);
    
    
    Cita confirmar(Long id);
}