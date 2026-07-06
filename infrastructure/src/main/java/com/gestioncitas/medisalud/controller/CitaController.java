package com.gestioncitas.medisalud.controller;

import com.gestioncitas.medisalud.application.dto.CitaResponse;
import com.gestioncitas.medisalud.application.dto.command.CitaCreateCommand;
import com.gestioncitas.medisalud.application.dto.command.CitaUpdateCommand;
import com.gestioncitas.medisalud.application.dto.command.ReprogramarCitaCommand;
import com.gestioncitas.medisalud.application.dto.query.CitaFiltroQuery;
import com.gestioncitas.medisalud.application.dto.query.DisponibilidadQuery;
import com.gestioncitas.medisalud.application.handler.CitaHandler;
import com.gestioncitas.medisalud.application.service.CitaConsultaApplicationService;
import com.gestioncitas.medisalud.application.service.CitaApplicationService;
import com.gestioncitas.medisalud.domain.model.Cita;
import com.gestioncitas.medisalud.domain.model.FranjaDisponible;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/citas")
public class CitaController {
    
    private final CitaHandler citaHandler;
    private final CitaConsultaApplicationService citaConsultaApplicationService;
    private final CitaApplicationService citaApplicationService;
    
    public CitaController(CitaHandler citaHandler, 
                          CitaConsultaApplicationService citaConsultaApplicationService,
                          CitaApplicationService citaApplicationService) {
        this.citaHandler = citaHandler;
        this.citaConsultaApplicationService = citaConsultaApplicationService;
        this.citaApplicationService = citaApplicationService;
    }
    
    @PostMapping
    public ResponseEntity<CitaResponse> crearCita(@Valid @RequestBody CitaCreateCommand command) {
        CitaResponse response = citaHandler.registrar(command);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    
    @GetMapping
    public ResponseEntity<List<CitaResponse>> listarCitas() {
        List<CitaResponse> response = citaHandler.listarTodos();
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<CitaResponse> obtenerCita(@PathVariable Long id) {
        CitaResponse response = citaHandler.obtenerPorId(id);
        return ResponseEntity.ok(response);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<CitaResponse> actualizarCita(@PathVariable Long id, 
                                                        @Valid @RequestBody CitaUpdateCommand command) {
        CitaResponse response = citaHandler.actualizar(id, command);
        return ResponseEntity.ok(response);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarCita(@PathVariable Long id) {
        citaHandler.eliminar(id);
        return ResponseEntity.noContent().build();
    }
    
    @PostMapping("/{id}/cancelar")
    public ResponseEntity<CitaResponse> cancelarCita(@PathVariable Long id) {
        CitaResponse response = citaHandler.cancelar(id);
        return ResponseEntity.ok(response);
    }
    
    @PostMapping("/{id}/reprogramar")
    public ResponseEntity<CitaResponse> reprogramarCita(@PathVariable Long id, 
                                                         @Valid @RequestBody ReprogramarCitaCommand command) {
        CitaResponse response = citaHandler.reprogramar(id, command);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/paciente/{pacienteId}")
    public ResponseEntity<List<CitaResponse>> listarPorPaciente(@PathVariable Long pacienteId) {
        List<CitaResponse> response = citaHandler.listarPorPaciente(pacienteId);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/medico/{medicoId}")
    public ResponseEntity<List<CitaResponse>> listarPorMedico(@PathVariable Long medicoId) {
        List<CitaResponse> response = citaHandler.listarPorMedico(medicoId);
        return ResponseEntity.ok(response);
    }
    
    @PostMapping("/disponibles")
    public ResponseEntity<List<FranjaDisponible>> obtenerDisponibles(@Valid @RequestBody DisponibilidadQuery query) {
        List<FranjaDisponible> response = citaConsultaApplicationService.obtenerDisponibles(query);
        return ResponseEntity.ok(response);
    }
    
    @PostMapping("/filtrar")
    public ResponseEntity<List<CitaResponse>> listarConFiltros(@RequestBody CitaFiltroQuery filtro) {
        List<Cita> citas = citaConsultaApplicationService.listarConFiltros(filtro);
        List<CitaResponse> response = citas.stream()
                .map(c -> toResponse(c))
                .toList();
        return ResponseEntity.ok(response);
    }
    
    private CitaResponse toResponse(Cita cita) {
        CitaResponse response = new CitaResponse();
        response.setId(cita.getId());
        response.setPacienteId(cita.getPacienteId());
        response.setMedicoId(cita.getMedicoId());
        response.setFechaHora(cita.getFechaHora());
        response.setEstado(cita.getEstado());
        response.setObservaciones(cita.getObservaciones());
        response.setFechaCancelacion(cita.getFechaCancelacion());
        return response;
    }
}