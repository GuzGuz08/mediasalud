package com.gestioncitas.medisalud.application.service;

import com.gestioncitas.medisalud.domain.model.Medico;
import com.gestioncitas.medisalud.domain.port.MedicoCommandPort;
import com.gestioncitas.medisalud.domain.port.MedicoQueryPort;
import com.gestioncitas.medisalud.domain.service.MedicoDomainService;
import org.springframework.stereotype.Service;
import java.util.List;


@Service
public class MedicoDomainServiceImpl implements MedicoDomainService {
    
    private final MedicoQueryPort medicoQueryPort;
    private final MedicoCommandPort medicoCommandPort;
    
    public MedicoDomainServiceImpl(MedicoQueryPort medicoQueryPort, MedicoCommandPort medicoCommandPort) {
        this.medicoQueryPort = medicoQueryPort;
        this.medicoCommandPort = medicoCommandPort;
    }
    
    @Override
    public Medico registrar(Medico medico) {

        if (medico.getEmail() != null && !medico.getEmail().isBlank()) {
            if (medicoQueryPort.existsByEmail(medico.getEmail())) {
                throw new IllegalArgumentException("Ya existe un médico con el email: " + medico.getEmail());
            }
        }

        return medicoCommandPort.create(medico);
    }
    
    @Override
    public Medico actualizar(Medico medico) {

        medicoQueryPort.findById(medico.getId())
                .orElseThrow(() -> new IllegalArgumentException("Médico no encontrado con ID: " + medico.getId()));

        return medicoCommandPort.update(medico);
    }
    
    @Override
    public void eliminar(Long id) {

        medicoQueryPort.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Médico no encontrado con ID: " + id));

        medicoCommandPort.deleteById(id);
    }
    
    @Override
    public Medico obtenerPorId(Long id) {
        return medicoQueryPort.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Médico no encontrado con ID: " + id));
    }
    
    @Override
    public List<Medico> listarTodos() {
        return medicoQueryPort.findAll();
    }
}