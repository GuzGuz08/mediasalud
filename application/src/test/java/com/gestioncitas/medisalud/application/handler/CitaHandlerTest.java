package com.gestioncitas.medisalud.application.handler;

import com.gestioncitas.medisalud.application.dto.CitaResponse;
import com.gestioncitas.medisalud.application.dto.command.CitaCreateCommand;
import com.gestioncitas.medisalud.application.dto.command.CitaUpdateCommand;
import com.gestioncitas.medisalud.application.dto.command.ReprogramarCitaCommand;
import com.gestioncitas.medisalud.application.handler.CitaHandler;
import com.gestioncitas.medisalud.application.service.CitaApplicationService;
import com.gestioncitas.medisalud.domain.model.Cita;
import com.gestioncitas.medisalud.domain.model.EstadoCita;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
class CitaHandlerTest {

    @Mock
    private CitaApplicationService citaApplicationService;

    private CitaHandler citaHandler;

    @BeforeEach
    void setUp() {
        citaHandler = new CitaHandler(citaApplicationService);
    }

    @Test
    void registrar_deberiaRetornarResponse() {
        CitaCreateCommand command = new CitaCreateCommand();
        command.setPacienteId(1L);
        command.setMedicoId(1L);
        command.setFechaHora(LocalDateTime.of(2026, 7, 10, 10, 0));

        Cita cita = new Cita();
        cita.setId(1L);
        cita.setPacienteId(1L);
        cita.setMedicoId(1L);
        cita.setFechaHora(LocalDateTime.of(2026, 7, 10, 10, 0));
        cita.setEstado(EstadoCita.PROGRAMADA);

        when(citaApplicationService.registrar(any(CitaCreateCommand.class))).thenReturn(cita);

        CitaResponse response = citaHandler.registrar(command);

        assertNotNull(response);
        assertEquals(1L, response.getId());
        assertEquals(1L, response.getPacienteId());
        assertEquals(1L, response.getMedicoId());
        verify(citaApplicationService, times(1)).registrar(command);
    }

    @Test
    void actualizar_deberiaRetornarResponse() {
        Long id = 1L;
        CitaUpdateCommand command = new CitaUpdateCommand();
        command.setPacienteId(1L);
        command.setMedicoId(2L);
        command.setFechaHora(LocalDateTime.of(2026, 7, 11, 14, 0));

        Cita cita = new Cita();
        cita.setId(id);
        cita.setPacienteId(1L);
        cita.setMedicoId(2L);
        cita.setFechaHora(LocalDateTime.of(2026, 7, 11, 14, 0));
        cita.setEstado(EstadoCita.PROGRAMADA);

        when(citaApplicationService.actualizar(eq(id), any(CitaUpdateCommand.class))).thenReturn(cita);

        CitaResponse response = citaHandler.actualizar(id, command);

        assertNotNull(response);
        assertEquals(id, response.getId());
        verify(citaApplicationService, times(1)).actualizar(id, command);
    }

    @Test
    void eliminar_deberiaLlamarService() {
        Long id = 1L;

        citaHandler.eliminar(id);

        verify(citaApplicationService, times(1)).eliminar(id);
    }

    @Test
    void obtenerPorId_deberiaRetornarResponse() {
        Long id = 1L;
        Cita cita = new Cita();
        cita.setId(id);
        cita.setPacienteId(1L);
        cita.setMedicoId(1L);
        cita.setFechaHora(LocalDateTime.of(2026, 7, 10, 10, 0));
        cita.setEstado(EstadoCita.PROGRAMADA);

        when(citaApplicationService.obtenerPorId(id)).thenReturn(cita);

        CitaResponse response = citaHandler.obtenerPorId(id);

        assertNotNull(response);
        assertEquals(id, response.getId());
        verify(citaApplicationService, times(1)).obtenerPorId(id);
    }

    @Test
    void listarTodos_deberiaRetornarLista() {
        List<Cita> citas = List.of(new Cita(), new Cita());
        when(citaApplicationService.listarTodos()).thenReturn(citas);

        List<CitaResponse> response = citaHandler.listarTodos();

        assertEquals(2, response.size());
        verify(citaApplicationService, times(1)).listarTodos();
    }

    @Test
    void listarTodos_vacio_deberiaRetornarListaVacia() {
        when(citaApplicationService.listarTodos()).thenReturn(List.of());

        List<CitaResponse> response = citaHandler.listarTodos();

        assertTrue(response.isEmpty());
    }

    @Test
    void listarPorPaciente_deberiaRetornarLista() {
        Long pacienteId = 1L;
        List<Cita> citas = List.of(new Cita());
        when(citaApplicationService.listarPorPaciente(pacienteId)).thenReturn(citas);

        List<CitaResponse> response = citaHandler.listarPorPaciente(pacienteId);

        assertEquals(1, response.size());
        verify(citaApplicationService, times(1)).listarPorPaciente(pacienteId);
    }

    @Test
    void listarPorMedico_deberiaRetornarLista() {
        Long medicoId = 1L;
        List<Cita> citas = List.of(new Cita());
        when(citaApplicationService.listarPorMedico(medicoId)).thenReturn(citas);

        List<CitaResponse> response = citaHandler.listarPorMedico(medicoId);

        assertEquals(1, response.size());
        verify(citaApplicationService, times(1)).listarPorMedico(medicoId);
    }

    @Test
    void cancelar_deberiaRetornarResponse() {
        Long id = 1L;
        Cita cita = new Cita();
        cita.setId(id);
        cita.setEstado(EstadoCita.CANCELADA);

        when(citaApplicationService.cancelar(id)).thenReturn(cita);

        CitaResponse response = citaHandler.cancelar(id);

        assertNotNull(response);
        assertEquals(EstadoCita.CANCELADA, response.getEstado());
        verify(citaApplicationService, times(1)).cancelar(id);
    }

    @Test
    void reprogramar_deberiaRetornarResponse() {
        Long id = 1L;
        ReprogramarCitaCommand command = new ReprogramarCitaCommand();
        command.setPacienteId(1L);
        command.setMedicoId(1L);
        command.setNuevaFechaHora(LocalDateTime.of(2026, 7, 12, 16, 0));

        Cita cita = new Cita();
        cita.setId(2L);
        cita.setPacienteId(1L);
        cita.setMedicoId(1L);
        cita.setFechaHora(LocalDateTime.of(2026, 7, 12, 16, 0));
        cita.setEstado(EstadoCita.PROGRAMADA);

        when(citaApplicationService.reprogramar(eq(id), any(ReprogramarCitaCommand.class))).thenReturn(cita);

        CitaResponse response = citaHandler.reprogramar(id, command);

        assertNotNull(response);
        assertEquals(2L, response.getId());
        verify(citaApplicationService, times(1)).reprogramar(id, command);
    }
}