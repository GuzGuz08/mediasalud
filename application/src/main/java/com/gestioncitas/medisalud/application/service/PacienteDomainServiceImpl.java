package com.gestioncitas.medisalud.application.service;

import com.gestioncitas.medisalud.domain.model.Paciente;
import com.gestioncitas.medisalud.domain.port.PacienteCommandPort;
import com.gestioncitas.medisalud.domain.port.PacienteQueryPort;
import com.gestioncitas.medisalud.domain.service.PacienteDomainService;
import org.springframework.stereotype.Service;
import java.util.List;


@Service
public class PacienteDomainServiceImpl implements PacienteDomainService {
    
    private final PacienteQueryPort pacienteQueryPort;
    private final PacienteCommandPort pacienteCommandPort;
    
    public PacienteDomainServiceImpl(PacienteQueryPort pacienteQueryPort, PacienteCommandPort pacienteCommandPort) {
        this.pacienteQueryPort = pacienteQueryPort;
        this.pacienteCommandPort = pacienteCommandPort;
    }
    
    @Override
    public Paciente registrar(Paciente paciente) {

        if (pacienteQueryPort.existsByDocumento(paciente.getDocumentoIdentidad())) {
            throw new IllegalArgumentException("Ya existe un paciente con el documento: " + paciente.getDocumentoIdentidad());
        }

        return pacienteCommandPort.create(paciente);
    }
    
    @Override
    public Paciente actualizar(Paciente paciente) {

        pacienteQueryPort.findById(paciente.getId())
                .orElseThrow(() -> new IllegalArgumentException("Paciente no encontrado con ID: " + paciente.getId()));

        return pacienteCommandPort.update(paciente);
    }
    
    @Override
    public void eliminar(Long id) {

        pacienteQueryPort.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Paciente no encontrado con ID: " + id));

        pacienteCommandPort.deleteById(id);
    }
    
    @Override
    public Paciente obtenerPorId(Long id) {
        return pacienteQueryPort.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Paciente no encontrado con ID: " + id));
    }
    
    @Override
    public List<Paciente> listarTodos() {
        return pacienteQueryPort.findAll();
    }
}