package com.gestioncitas.medisalud.application.service;

import com.gestioncitas.medisalud.application.dto.query.CitaFiltroQuery;
import com.gestioncitas.medisalud.application.dto.query.DisponibilidadQuery;
import com.gestioncitas.medisalud.domain.model.Cita;
import com.gestioncitas.medisalud.domain.model.EstadoCita;
import com.gestioncitas.medisalud.domain.model.FranjaDisponible;
import com.gestioncitas.medisalud.domain.service.CitaDomainService;
import com.gestioncitas.medisalud.domain.service.DisponibilidadDomainService;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;


@Service
public class CitaConsultaApplicationService {
    
    private final CitaDomainService citaDomainService;
    private final DisponibilidadDomainService disponibilidadDomainService;
    
    public CitaConsultaApplicationService(CitaDomainService citaDomainService, 
                                         DisponibilidadDomainService disponibilidadDomainService) {
        this.citaDomainService = citaDomainService;
        this.disponibilidadDomainService = disponibilidadDomainService;
    }
    
    
    public List<FranjaDisponible> obtenerDisponibles(DisponibilidadQuery query) {
        return disponibilidadDomainService.obtenerDisponibles(
                query.getMedicoId(), 
                query.getFechaInicio(), 
                query.getFechaFin()
        );
    }
    
    
    public List<Cita> listarConFiltros(CitaFiltroQuery filtro) {
        List<Cita> todas = citaDomainService.listarTodos();
        
        return todas.stream()
                .filter(c -> filtro.getMedicoId() == null || c.getMedicoId().equals(filtro.getMedicoId()))
                .filter(c -> filtro.getPacienteId() == null || c.getPacienteId().equals(filtro.getPacienteId()))
                .filter(c -> filtro.getEstado() == null || c.getEstado().name().equals(filtro.getEstado()))
                .filter(c -> filtro.getFechaInicio() == null || !c.getFechaHora().isBefore(filtro.getFechaInicio()))
                .filter(c -> filtro.getFechaFin() == null || !c.getFechaHora().isAfter(filtro.getFechaFin()))
                .collect(Collectors.toList());
    }
}