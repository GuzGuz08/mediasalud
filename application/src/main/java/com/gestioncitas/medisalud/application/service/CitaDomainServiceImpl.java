package com.gestioncitas.medisalud.application.service;

import com.gestioncitas.medisalud.domain.model.Cita;
import com.gestioncitas.medisalud.domain.port.CitaCommandPort;
import com.gestioncitas.medisalud.domain.port.CitaQueryPort;
import com.gestioncitas.medisalud.domain.service.CitaDomainService;
import org.springframework.stereotype.Service;
import java.util.List;


@Service
public class CitaDomainServiceImpl implements CitaDomainService {
    
    private final CitaQueryPort citaQueryPort;
    private final CitaCommandPort citaCommandPort;
    
    public CitaDomainServiceImpl(CitaQueryPort citaQueryPort, CitaCommandPort citaCommandPort) {
        this.citaQueryPort = citaQueryPort;
        this.citaCommandPort = citaCommandPort;
    }
    
    @Override
    public Cita registrar(Cita cita) {
        return citaCommandPort.create(cita);
    }
    
    @Override
    public Cita actualizar(Cita cita) {
        return citaCommandPort.update(cita);
    }
    
    @Override
    public void eliminar(Long id) {
        citaCommandPort.deleteById(id);
    }
    
    @Override
    public Cita obtenerPorId(Long id) {
        return citaQueryPort.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Cita no encontrada con ID: " + id));
    }
    
    @Override
    public List<Cita> listarTodos() {
        return citaQueryPort.findAll();
    }
    
    @Override
    public List<Cita> listarPorPaciente(Long pacienteId) {
        return citaQueryPort.findByPacienteId(pacienteId);
    }
    
    @Override
    public List<Cita> listarPorMedico(Long medicoId) {
        return citaQueryPort.findByMedicoId(medicoId);
    }
    
    @Override
    public Cita cancelar(Long id) {
        Cita cita = obtenerPorId(id);
        cita.cancelar();
        return citaCommandPort.update(cita);
    }
    
    @Override
    public Cita confirmar(Long id) {
        Cita cita = obtenerPorId(id);
        cita.confirmar();
        return citaCommandPort.update(cita);
    }
}