package com.gestioncitas.medisalud.application.service;

import com.gestioncitas.medisalud.domain.model.FranjaDisponible;
import com.gestioncitas.medisalud.domain.port.CitaQueryPort;
import com.gestioncitas.medisalud.domain.service.DisponibilidadDomainService;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;


@Service
public class DisponibilidadDomainServiceImpl implements DisponibilidadDomainService {
    
    private final CitaQueryPort citaQueryPort;
    
    public DisponibilidadDomainServiceImpl(CitaQueryPort citaQueryPort) {
        this.citaQueryPort = citaQueryPort;
    }
    
    @Override
    public List<FranjaDisponible> obtenerDisponibles(Long medicoId, LocalDateTime fechaInicio, LocalDateTime fechaFin) {

        List<FranjaDisponible> disponibles = generarTodasLasFranjas(fechaInicio, fechaFin);

        Set<LocalDateTime> citasOcupadas = citaQueryPort.findByMedicoId(medicoId).stream()
                .filter(cita -> !cita.getEstado().name().equals("CANCELADA") && 
                               !cita.getEstado().name().equals("FINALIZADA"))
                .map(cita -> cita.getFechaHora())
                .collect(Collectors.toSet());

        return disponibles.stream()
                .filter(franja -> !citasOcupadas.contains(franja.getInicio()))
                .collect(Collectors.toList());
    }
    
    private List<FranjaDisponible> generarTodasLasFranjas(LocalDateTime inicio, LocalDateTime fin) {
        List<FranjaDisponible> franjas = new ArrayList<>();
        LocalDateTime actual = inicio;
        
        while (actual.isBefore(fin)) {
            LocalDateTime finFranja = actual.plusMinutes(30);
            franjas.add(new FranjaDisponible(actual, finFranja));
            actual = finFranja;
        }
        
        return franjas;
    }
}