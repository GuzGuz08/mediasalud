package com.gestioncitas.medisalud.controller;

import com.gestioncitas.medisalud.application.dto.MedicoResponse;
import com.gestioncitas.medisalud.application.dto.command.MedicoCreateCommand;
import com.gestioncitas.medisalud.application.dto.command.MedicoUpdateCommand;
import com.gestioncitas.medisalud.application.handler.MedicoHandler;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
@RequestMapping("/api/v1/medicos")
public class MedicoController {
    
    private final MedicoHandler medicoHandler;
    
    public MedicoController(MedicoHandler medicoHandler) {
        this.medicoHandler = medicoHandler;
    }
    
    
    @PostMapping
    public ResponseEntity<MedicoResponse> crearMedico(@Valid @RequestBody MedicoCreateCommand command) {
        MedicoResponse response = medicoHandler.registrar(command);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    
    
    @GetMapping
    public ResponseEntity<List<MedicoResponse>> listarMedicos() {
        List<MedicoResponse> response = medicoHandler.listarTodos();
        return ResponseEntity.ok(response);
    }
    
    
    @GetMapping("/{id}")
    public ResponseEntity<MedicoResponse> obtenerMedico(@PathVariable Long id) {
        MedicoResponse response = medicoHandler.obtenerPorId(id);
        return ResponseEntity.ok(response);
    }
    
    
    @PutMapping("/{id}")
    public ResponseEntity<MedicoResponse> actualizarMedico(@PathVariable Long id, 
                                                          @Valid @RequestBody MedicoUpdateCommand command) {
        MedicoResponse response = medicoHandler.actualizar(id, command);
        return ResponseEntity.ok(response);
    }
    
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarMedico(@PathVariable Long id) {
        medicoHandler.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}