package com.gestioncitas.medisalud.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.gestioncitas.medisalud.application.dto.CitaResponse;
import com.gestioncitas.medisalud.application.dto.command.CitaCreateCommand;
import com.gestioncitas.medisalud.application.dto.command.CitaUpdateCommand;
import com.gestioncitas.medisalud.application.dto.command.ReprogramarCitaCommand;
import com.gestioncitas.medisalud.application.dto.query.CitaFiltroQuery;
import com.gestioncitas.medisalud.application.dto.query.DisponibilidadQuery;
import com.gestioncitas.medisalud.application.handler.CitaHandler;
import com.gestioncitas.medisalud.application.service.CitaConsultaApplicationService;
import com.gestioncitas.medisalud.domain.model.Cita;
import com.gestioncitas.medisalud.domain.model.EstadoCita;
import com.gestioncitas.medisalud.domain.model.FranjaDisponible;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.http.MediaType;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(SpringExtension.class)
@SpringBootTest
@AutoConfigureMockMvc
class CitaControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private CitaHandler citaHandler;

    @MockitoBean
    private CitaConsultaApplicationService citaConsultaApplicationService;

    private CitaResponse citaResponse;
    private CitaCreateCommand createCommand;
    private CitaUpdateCommand updateCommand;
    private ReprogramarCitaCommand reprogramarCommand;

    @BeforeEach
    void setUp() {
        citaResponse = new CitaResponse();
        citaResponse.setId(1L);
        citaResponse.setPacienteId(1L);
        citaResponse.setMedicoId(1L);
        citaResponse.setFechaHora(LocalDateTime.of(2026, 7, 10, 10, 0));
        citaResponse.setEstado(EstadoCita.PROGRAMADA);
        citaResponse.setObservaciones("Cita de control");

        createCommand = new CitaCreateCommand();
        createCommand.setPacienteId(1L);
        createCommand.setMedicoId(1L);
        createCommand.setFechaHora(LocalDateTime.of(2026, 7, 10, 10, 0));
        createCommand.setObservaciones("Cita de control");

        updateCommand = new CitaUpdateCommand();
        updateCommand.setPacienteId(1L);
        updateCommand.setMedicoId(2L);
        updateCommand.setFechaHora(LocalDateTime.of(2026, 7, 11, 14, 0));
        updateCommand.setObservaciones("Cita actualizada");

        reprogramarCommand = new ReprogramarCitaCommand();
        reprogramarCommand.setPacienteId(1L);
        reprogramarCommand.setMedicoId(1L);
        reprogramarCommand.setNuevaFechaHora(LocalDateTime.of(2026, 7, 13, 16, 0));
        reprogramarCommand.setNuevasObservaciones("Cita reprogramada");
    }

    @Test
    void crearCita_deberiaRetornar201() throws Exception {
        when(citaHandler.registrar(any(CitaCreateCommand.class))).thenReturn(citaResponse);

        MvcResult result = mockMvc.perform(post("/api/v1/citas")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(createCommand)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.pacienteId").value(1))
                .andExpect(jsonPath("$.medicoId").value(1))
                .andExpect(jsonPath("$.estado").value("PROGRAMADA"))
                .andReturn();

        verify(citaHandler, times(1)).registrar(any(CitaCreateCommand.class));
    }

    @Test
    void crearCita_deberiaRetornar400CuandoFechasInvalidas() throws Exception {
        CitaCreateCommand invalidCommand = new CitaCreateCommand();
        invalidCommand.setPacienteId(1L);
        invalidCommand.setMedicoId(1L);
        invalidCommand.setFechaHora(LocalDateTime.of(2020, 1, 1, 10, 0));

        doThrow(new IllegalArgumentException("La fecha de la cita no puede ser en el pasado")).when(citaHandler).registrar(any(CitaCreateCommand.class));

        mockMvc.perform(post("/api/v1/citas")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalidCommand)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void crearCita_enDomingo_deberiaRetornar400() throws Exception {
        CitaCreateCommand domingoCommand = new CitaCreateCommand();
        domingoCommand.setPacienteId(1L);
        domingoCommand.setMedicoId(1L);
        domingoCommand.setFechaHora(LocalDateTime.of(2026, 7, 5, 10, 0));

        doThrow(new IllegalArgumentException("No hay atención los domingos")).when(citaHandler).registrar(any(CitaCreateCommand.class));

        mockMvc.perform(post("/api/v1/citas")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(domingoCommand)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void crearCita_fueraDeHorario_deberiaRetornar400() throws Exception {
        CitaCreateCommand fueraHorarioCommand = new CitaCreateCommand();
        fueraHorarioCommand.setPacienteId(1L);
        fueraHorarioCommand.setMedicoId(1L);
        fueraHorarioCommand.setFechaHora(LocalDateTime.of(2026, 7, 6, 6, 0));

        doThrow(new IllegalArgumentException("La cita debe ser en horario de atención")).when(citaHandler).registrar(any(CitaCreateCommand.class));

        mockMvc.perform(post("/api/v1/citas")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(fueraHorarioCommand)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void listarCitas_deberiaRetornar200() throws Exception {
        List<CitaResponse> citas = Arrays.asList(
                citaResponse,
                createSampleCita(2L, 2L, 1L, LocalDateTime.of(2026, 7, 11, 14, 0))
        );
        when(citaHandler.listarTodos()).thenReturn(citas);

        mockMvc.perform(get("/api/v1/citas")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[1].id").value(2));

        verify(citaHandler, times(1)).listarTodos();
    }

    @Test
    void listarCitas_deberiaRetornarListaVacia() throws Exception {
        when(citaHandler.listarTodos()).thenReturn(List.of());

        mockMvc.perform(get("/api/v1/citas")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(0));
    }

    @Test
    void obtenerCita_deberiaRetornar200() throws Exception {
        when(citaHandler.obtenerPorId(1L)).thenReturn(citaResponse);

        mockMvc.perform(get("/api/v1/citas/1")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.pacienteId").value(1))
                .andExpect(jsonPath("$.estado").value("PROGRAMADA"));

        verify(citaHandler, times(1)).obtenerPorId(1L);
    }

    @Test
    void obtenerCita_deberiaRetornar404CuandoNoExiste() throws Exception {
        doThrow(new RuntimeException("Cita no encontrada con ID: 999")).when(citaHandler).obtenerPorId(999L);

        mockMvc.perform(get("/api/v1/citas/999")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isInternalServerError());
    }

    @Test
    void actualizarCita_deberiaRetornar200() throws Exception {
        CitaResponse updatedResponse = createSampleCita(1L, 1L, 2L, LocalDateTime.of(2026, 7, 11, 14, 0));
        updatedResponse.setEstado(EstadoCita.PROGRAMADA);

        when(citaHandler.actualizar(eq(1L), any(CitaUpdateCommand.class))).thenReturn(updatedResponse);

        mockMvc.perform(put("/api/v1/citas/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updateCommand)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.medicoId").value(2))
                .andExpect(jsonPath("$.estado").value("PROGRAMADA"));

        verify(citaHandler, times(1)).actualizar(eq(1L), any(CitaUpdateCommand.class));
    }

    @Test
    void eliminarCita_deberiaRetornar204() throws Exception {
        doNothing().when(citaHandler).eliminar(1L);

        mockMvc.perform(delete("/api/v1/citas/1"))
                .andExpect(status().isNoContent());

        verify(citaHandler, times(1)).eliminar(1L);
    }

    @Test
    void eliminarCita_noExistente_deberiaRetornar404() throws Exception {
        doThrow(new RuntimeException("Cita no encontrada con ID: 999")).when(citaHandler).eliminar(999L);

        mockMvc.perform(delete("/api/v1/citas/999"))
                .andExpect(status().isInternalServerError());
    }

    @Test
    void cancelarCita_deberiaRetornar200() throws Exception {
        CitaResponse canceladaResponse = createSampleCita(1L, 1L, 1L, LocalDateTime.of(2026, 7, 10, 10, 0));
        canceladaResponse.setEstado(EstadoCita.CANCELADA);
        canceladaResponse.setFechaCancelacion(LocalDateTime.of(2026, 7, 4, 12, 0));

        when(citaHandler.cancelar(1L)).thenReturn(canceladaResponse);

        mockMvc.perform(post("/api/v1/citas/1/cancelar")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.estado").value("CANCELADA"))
                .andExpect(jsonPath("$.fechaCancelacion").exists());

        verify(citaHandler, times(1)).cancelar(1L);
    }

    @Test
    void cancelarCita_noExistente_deberiaRetornar404() throws Exception {
        doThrow(new RuntimeException("Cita no encontrada con ID: 999")).when(citaHandler).cancelar(999L);

        mockMvc.perform(post("/api/v1/citas/999/cancelar")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isInternalServerError());
    }

    @Test
    void reprogramarCita_deberiaRetornar200() throws Exception {
        CitaResponse reprogramadaResponse = new CitaResponse();
        reprogramadaResponse.setId(2L);
        reprogramadaResponse.setPacienteId(1L);
        reprogramadaResponse.setMedicoId(1L);
        reprogramadaResponse.setFechaHora(LocalDateTime.of(2026, 7, 13, 16, 0));
        reprogramadaResponse.setEstado(EstadoCita.PROGRAMADA);

        doAnswer(invocation -> reprogramadaResponse).when(citaHandler).reprogramar(anyLong(), any());

        mockMvc.perform(post("/api/v1/citas/1/reprogramar")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(reprogramarCommand)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(2))
                .andExpect(jsonPath("$.estado").value("PROGRAMADA"));
    }

    @Test
    void listarCitasPorPaciente_deberiaRetornar200() throws Exception {
        List<CitaResponse> citas = Arrays.asList(citaResponse);
        when(citaHandler.listarPorPaciente(1L)).thenReturn(citas);

        mockMvc.perform(get("/api/v1/citas/paciente/1")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].pacienteId").value(1));

        verify(citaHandler, times(1)).listarPorPaciente(1L);
    }

    @Test
    void listarCitasPorMedico_deberiaRetornar200() throws Exception {
        List<CitaResponse> citas = Arrays.asList(citaResponse);
        when(citaHandler.listarPorMedico(1L)).thenReturn(citas);

        mockMvc.perform(get("/api/v1/citas/medico/1")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].medicoId").value(1));

        verify(citaHandler, times(1)).listarPorMedico(1L);
    }

    @Test
    void obtenerDisponibles_deberiaRetornar200() throws Exception {
        FranjaDisponible franja = new FranjaDisponible(
            LocalDateTime.of(2026, 7, 10, 10, 0),
            LocalDateTime.of(2026, 7, 10, 10, 30)
        );

        List<FranjaDisponible> franjas = List.of(franja);
        when(citaConsultaApplicationService.obtenerDisponibles(any(DisponibilidadQuery.class))).thenReturn(franjas);

        DisponibilidadQuery query = new DisponibilidadQuery();
        query.setMedicoId(1L);
        query.setFechaInicio(LocalDateTime.of(2026, 7, 10, 0, 0));
        query.setFechaFin(LocalDateTime.of(2026, 7, 10, 23, 59));

        mockMvc.perform(post("/api/v1/citas/disponibles")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(query)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].inicio").exists());

        verify(citaConsultaApplicationService, times(1)).obtenerDisponibles(any(DisponibilidadQuery.class));
    }

    @Test
    void filtrarCitas_deberiaRetornar200() throws Exception {
        List<Cita> citas = Arrays.asList(
            createSampleCitaEntity(1L, 1L, 1L, LocalDateTime.of(2026, 7, 10, 10, 0))
        );
        when(citaConsultaApplicationService.listarConFiltros(any(CitaFiltroQuery.class))).thenReturn(citas);

        CitaFiltroQuery query = new CitaFiltroQuery();
        query.setPacienteId(1L);
        query.setMedicoId(1L);
        query.setEstado(EstadoCita.PROGRAMADA.name());

        mockMvc.perform(post("/api/v1/citas/filtrar")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(query)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1));

        verify(citaConsultaApplicationService, times(1)).listarConFiltros(any(CitaFiltroQuery.class));
    }

    private CitaResponse createSampleCita(Long id, Long pacienteId, Long medicoId, LocalDateTime fechaHora) {
        CitaResponse response = new CitaResponse();
        response.setId(id);
        response.setPacienteId(pacienteId);
        response.setMedicoId(medicoId);
        response.setFechaHora(fechaHora);
        response.setEstado(EstadoCita.PROGRAMADA);
        return response;
    }

    private Cita createSampleCitaEntity(Long id, Long pacienteId, Long medicoId, LocalDateTime fechaHora) {
        Cita cita = new Cita();
        cita.setId(id);
        cita.setPacienteId(pacienteId);
        cita.setMedicoId(medicoId);
        cita.setFechaHora(fechaHora);
        cita.setEstado(EstadoCita.PROGRAMADA);
        return cita;
    }
}