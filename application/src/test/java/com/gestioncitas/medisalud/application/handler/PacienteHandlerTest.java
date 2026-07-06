package com.gestioncitas.medisalud.application.handler;

import com.gestioncitas.medisalud.application.dto.PacienteResponse;
import com.gestioncitas.medisalud.application.dto.command.PacienteCreateCommand;
import com.gestioncitas.medisalud.application.dto.command.PacienteUpdateCommand;
import com.gestioncitas.medisalud.application.handler.PacienteHandler;
import com.gestioncitas.medisalud.application.service.PacienteApplicationService;
import com.gestioncitas.medisalud.domain.model.Paciente;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
class PacienteHandlerTest {

    @Mock
    private PacienteApplicationService pacienteApplicationService;

    private PacienteHandler pacienteHandler;

    @BeforeEach
    void setUp() {
        pacienteHandler = new PacienteHandler(pacienteApplicationService);
    }

    @Test
    void registrar_deberiaRetornarResponse() {
        PacienteCreateCommand command = new PacienteCreateCommand();
        command.setNombreCompleto("Maria Garcia");
        command.setDocumentoIdentidad("12345678");
        command.setTelefono("987654321");
        command.setEmail("maria@test.com");
        command.setFechaNacimiento("1990-05-15");

        Paciente paciente = new Paciente();
        paciente.setId(1L);
        paciente.setNombreCompleto("Maria Garcia");
        paciente.setDocumentoIdentidad("12345678");
        paciente.setTelefono("987654321");
        paciente.setEmail("maria@test.com");
        paciente.setFechaNacimiento("1990-05-15");

        when(pacienteApplicationService.registrar(any(PacienteCreateCommand.class))).thenReturn(paciente);

        PacienteResponse response = pacienteHandler.registrar(command);

        assertNotNull(response);
        assertEquals(1L, response.getId());
        assertEquals("Maria Garcia", response.getNombreCompleto());
        assertEquals("12345678", response.getDocumentoIdentidad());
        verify(pacienteApplicationService, times(1)).registrar(command);
    }

    @Test
    void actualizar_deberiaRetornarResponse() {
        Long id = 1L;
        PacienteUpdateCommand command = new PacienteUpdateCommand();
        command.setNombreCompleto("Maria Garcia Actualizada");
        command.setTelefono("111222333");
        command.setEmail("maria.updated@test.com");
        command.setFechaNacimiento("1990-05-15");

        Paciente paciente = new Paciente();
        paciente.setId(id);
        paciente.setNombreCompleto("Maria Garcia Actualizada");
        paciente.setDocumentoIdentidad("12345678");
        paciente.setTelefono("111222333");
        paciente.setEmail("maria.updated@test.com");
        paciente.setFechaNacimiento("1990-05-15");

        when(pacienteApplicationService.actualizar(eq(id), any(PacienteUpdateCommand.class))).thenReturn(paciente);

        PacienteResponse response = pacienteHandler.actualizar(id, command);

        assertNotNull(response);
        assertEquals(id, response.getId());
        assertEquals("Maria Garcia Actualizada", response.getNombreCompleto());
        verify(pacienteApplicationService, times(1)).actualizar(id, command);
    }

    @Test
    void eliminar_deberiaLlamarService() {
        Long id = 1L;

        pacienteHandler.eliminar(id);

        verify(pacienteApplicationService, times(1)).eliminar(id);
    }

    @Test
    void obtenerPorId_deberiaRetornarResponse() {
        Long id = 1L;
        Paciente paciente = new Paciente();
        paciente.setId(id);
        paciente.setNombreCompleto("Maria Garcia");
        paciente.setDocumentoIdentidad("12345678");
        paciente.setTelefono("987654321");
        paciente.setEmail("maria@test.com");
        paciente.setFechaNacimiento("1990-05-15");

        when(pacienteApplicationService.obtenerPorId(id)).thenReturn(paciente);

        PacienteResponse response = pacienteHandler.obtenerPorId(id);

        assertNotNull(response);
        assertEquals(id, response.getId());
        assertEquals("Maria Garcia", response.getNombreCompleto());
        assertEquals("12345678", response.getDocumentoIdentidad());
        verify(pacienteApplicationService, times(1)).obtenerPorId(id);
    }

    @Test
    void listarTodos_deberiaRetornarLista() {
        List<Paciente> pacientes = List.of(new Paciente(), new Paciente());
        when(pacienteApplicationService.listarTodos()).thenReturn(pacientes);

        List<PacienteResponse> response = pacienteHandler.listarTodos();

        assertEquals(2, response.size());
        verify(pacienteApplicationService, times(1)).listarTodos();
    }

    @Test
    void listarTodos_vacio_deberiaRetornarListaVacia() {
        when(pacienteApplicationService.listarTodos()).thenReturn(List.of());

        List<PacienteResponse> response = pacienteHandler.listarTodos();

        assertTrue(response.isEmpty());
    }

    @Test
    void toResponse_deberiaCopiarTodosLosCampos() {
        Paciente paciente = new Paciente();
        paciente.setId(1L);
        paciente.setNombreCompleto("Maria Garcia");
        paciente.setDocumentoIdentidad("12345678");
        paciente.setTelefono("987654321");
        paciente.setEmail("maria@test.com");
        paciente.setFechaNacimiento("1990-05-15");

        when(pacienteApplicationService.obtenerPorId(1L)).thenReturn(paciente);

        PacienteResponse result = pacienteHandler.obtenerPorId(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Maria Garcia", result.getNombreCompleto());
        assertEquals("12345678", result.getDocumentoIdentidad());
        assertEquals("987654321", result.getTelefono());
        assertEquals("maria@test.com", result.getEmail());
        assertEquals("1990-05-15", result.getFechaNacimiento());
    }
}