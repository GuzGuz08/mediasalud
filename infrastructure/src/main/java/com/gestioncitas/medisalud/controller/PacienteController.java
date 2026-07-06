package com.gestioncitas.medisalud.controller;

import com.gestioncitas.medisalud.application.dto.PacienteResponse;
import com.gestioncitas.medisalud.application.dto.command.PacienteCreateCommand;
import com.gestioncitas.medisalud.application.dto.command.PacienteUpdateCommand;
import com.gestioncitas.medisalud.application.handler.PacienteHandler;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
@RequestMapping("/api/v1/pacientes")
public class PacienteController {
    
    private final PacienteHandler pacienteHandler;
    
    public PacienteController(PacienteHandler pacienteHandler) {
        this.pacienteHandler = pacienteHandler;
    }
    
    
    @PostMapping
    public ResponseEntity<PacienteResponse> crearPaciente(@Valid @RequestBody PacienteCreateCommand command) {
        PacienteResponse response = pacienteHandler.registrar(command);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    
    
    @GetMapping
    public ResponseEntity<List<PacienteResponse>> listarPacientes() {
        List<PacienteResponse> response = pacienteHandler.listarTodos();
        return ResponseEntity.ok(response);
    }
    
    
    @GetMapping("/{id}")
    public ResponseEntity<PacienteResponse> obtenerPaciente(@PathVariable Long id) {
        PacienteResponse response = pacienteHandler.obtenerPorId(id);
        return ResponseEntity.ok(response);
    }
    
    
    @PutMapping("/{id}")
    public ResponseEntity<PacienteResponse> actualizarPaciente(@PathVariable Long id, 
                                                              @Valid @RequestBody PacienteUpdateCommand command) {
        PacienteResponse response = pacienteHandler.actualizar(id, command);
        return ResponseEntity.ok(response);
    }
    
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarPaciente(@PathVariable Long id) {
        pacienteHandler.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}