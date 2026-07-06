package com.gestioncitas.medisalud.application.handler;

import com.gestioncitas.medisalud.application.dto.MedicoResponse;
import com.gestioncitas.medisalud.application.dto.command.MedicoCreateCommand;
import com.gestioncitas.medisalud.application.dto.command.MedicoUpdateCommand;
import com.gestioncitas.medisalud.application.handler.MedicoHandler;
import com.gestioncitas.medisalud.application.service.MedicoApplicationService;
import com.gestioncitas.medisalud.domain.model.Medico;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
class MedicoHandlerTest {

    @Mock
    private MedicoApplicationService medicoApplicationService;

    private MedicoHandler medicoHandler;

    @BeforeEach
    void setUp() {
        medicoHandler = new MedicoHandler(medicoApplicationService);
    }

    @Test
    void registrar_deberiaRetornarResponse() {
        MedicoCreateCommand command = new MedicoCreateCommand();
        command.setNombreCompleto("Dr. Juan Perez");
        command.setEspecialidad("Cardiologia");
        command.setTelefono("123456789");
        command.setEmail("juan@test.com");

        Medico medico = new Medico();
        medico.setId(1L);
        medico.setNombreCompleto("Dr. Juan Perez");
        medico.setEspecialidad("Cardiologia");
        medico.setTelefono("123456789");
        medico.setEmail("juan@test.com");

        when(medicoApplicationService.registrar(any(MedicoCreateCommand.class))).thenReturn(medico);

        MedicoResponse response = medicoHandler.registrar(command);

        assertNotNull(response);
        assertEquals(1L, response.getId());
        assertEquals("Dr. Juan Perez", response.getNombreCompleto());
        assertEquals("Cardiologia", response.getEspecialidad());
        verify(medicoApplicationService, times(1)).registrar(command);
    }

    @Test
    void actualizar_deberiaRetornarResponse() {
        Long id = 1L;
        MedicoUpdateCommand command = new MedicoUpdateCommand();
        command.setNombreCompleto("Dr. Juan Perez Actualizado");
        command.setEspecialidad("Neurologia");
        command.setTelefono("987654321");
        command.setEmail("juan.updated@test.com");

        Medico medico = new Medico();
        medico.setId(id);
        medico.setNombreCompleto("Dr. Juan Perez Actualizado");
        medico.setEspecialidad("Neurologia");
        medico.setTelefono("987654321");
        medico.setEmail("juan.updated@test.com");

        when(medicoApplicationService.actualizar(eq(id), any(MedicoUpdateCommand.class))).thenReturn(medico);

        MedicoResponse response = medicoHandler.actualizar(id, command);

        assertNotNull(response);
        assertEquals(id, response.getId());
        assertEquals("Dr. Juan Perez Actualizado", response.getNombreCompleto());
        verify(medicoApplicationService, times(1)).actualizar(id, command);
    }

    @Test
    void eliminar_deberiaLlamarService() {
        Long id = 1L;

        medicoHandler.eliminar(id);

        verify(medicoApplicationService, times(1)).eliminar(id);
    }

    @Test
    void obtenerPorId_deberiaRetornarResponse() {
        Long id = 1L;
        Medico medico = new Medico();
        medico.setId(id);
        medico.setNombreCompleto("Dr. Juan Perez");
        medico.setEspecialidad("Cardiologia");
        medico.setTelefono("123456789");
        medico.setEmail("juan@test.com");

        when(medicoApplicationService.obtenerPorId(id)).thenReturn(medico);

        MedicoResponse response = medicoHandler.obtenerPorId(id);

        assertNotNull(response);
        assertEquals(id, response.getId());
        assertEquals("Dr. Juan Perez", response.getNombreCompleto());
        verify(medicoApplicationService, times(1)).obtenerPorId(id);
    }

    @Test
    void listarTodos_deberiaRetornarLista() {
        List<Medico> medicos = List.of(new Medico(), new Medico());
        when(medicoApplicationService.listarTodos()).thenReturn(medicos);

        List<MedicoResponse> response = medicoHandler.listarTodos();

        assertEquals(2, response.size());
        verify(medicoApplicationService, times(1)).listarTodos();
    }

    @Test
    void listarTodos_vacio_deberiaRetornarListaVacia() {
        when(medicoApplicationService.listarTodos()).thenReturn(List.of());

        List<MedicoResponse> response = medicoHandler.listarTodos();

        assertTrue(response.isEmpty());
    }

    @Test
    void toResponse_deberiaCopiarTodosLosCampos() {
        Medico medico = new Medico();
        medico.setId(1L);
        medico.setNombreCompleto("Dr. Juan Perez");
        medico.setEspecialidad("Cardiologia");
        medico.setTelefono("123456789");
        medico.setEmail("juan@test.com");

        MedicoResponse response = null;

        when(medicoApplicationService.obtenerPorId(1L)).thenReturn(medico);

        MedicoResponse result = medicoHandler.obtenerPorId(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Dr. Juan Perez", result.getNombreCompleto());
        assertEquals("Cardiologia", result.getEspecialidad());
        assertEquals("123456789", result.getTelefono());
        assertEquals("juan@test.com", result.getEmail());
    }
}