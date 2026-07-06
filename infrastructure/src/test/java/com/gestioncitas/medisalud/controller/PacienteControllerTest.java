package com.gestioncitas.medisalud.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.gestioncitas.medisalud.application.dto.PacienteResponse;
import com.gestioncitas.medisalud.application.dto.command.PacienteCreateCommand;
import com.gestioncitas.medisalud.application.dto.command.PacienteUpdateCommand;
import com.gestioncitas.medisalud.application.handler.PacienteHandler;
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

import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(SpringExtension.class)
@SpringBootTest
@AutoConfigureMockMvc
class PacienteControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private PacienteHandler pacienteHandler;

    private PacienteResponse pacienteResponse;
    private PacienteCreateCommand createCommand;
    private PacienteUpdateCommand updateCommand;

    @BeforeEach
    void setUp() {
        pacienteResponse = new PacienteResponse();
        pacienteResponse.setId(1L);
        pacienteResponse.setNombreCompleto("Maria Rodriguez");
        pacienteResponse.setDocumentoIdentidad("001-1234567-8");
        pacienteResponse.setTelefono("809-555-9876");
        pacienteResponse.setEmail("maria.rodriguez@gmail.com");
        pacienteResponse.setFechaNacimiento("1990-05-15");

        createCommand = new PacienteCreateCommand();
        createCommand.setNombreCompleto("Maria Rodriguez");
        createCommand.setDocumentoIdentidad("001-1234567-8");
        createCommand.setTelefono("809-555-9876");
        createCommand.setEmail("maria.rodriguez@gmail.com");
        createCommand.setFechaNacimiento("1990-05-15");

        updateCommand = new PacienteUpdateCommand();
        updateCommand.setNombreCompleto("Maria Rodriguez Actualizada");
        updateCommand.setTelefono("809-555-4321");
        updateCommand.setEmail("maria.actualizada@gmail.com");
        updateCommand.setFechaNacimiento("1990-05-15");
    }

    @Test
    void crearPaciente_deberiaRetornar201() throws Exception {
        when(pacienteHandler.registrar(any(PacienteCreateCommand.class))).thenReturn(pacienteResponse);

        MvcResult result = mockMvc.perform(post("/api/v1/pacientes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(createCommand)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.nombreCompleto").value("Maria Rodriguez"))
                .andExpect(jsonPath("$.documentoIdentidad").value("001-1234567-8"))
                .andExpect(jsonPath("$.telefono").value("809-555-9876"))
                .andExpect(jsonPath("$.email").value("maria.rodriguez@gmail.com"))
                .andExpect(jsonPath("$.fechaNacimiento").value("1990-05-15"))
                .andReturn();

        verify(pacienteHandler, times(1)).registrar(any(PacienteCreateCommand.class));
    }

    @Test
    void crearPaciente_deberiaRetornar400CuandoCamposObligatoriosFaltan() throws Exception {
        PacienteCreateCommand invalidCommand = new PacienteCreateCommand();
        invalidCommand.setNombreCompleto("");
        invalidCommand.setDocumentoIdentidad("");
        invalidCommand.setTelefono("");
        invalidCommand.setEmail("");

        mockMvc.perform(post("/api/v1/pacientes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalidCommand)))
                .andExpect(status().isBadRequest());

        verify(pacienteHandler, never()).registrar(any());
    }

    @Test
    void crearPaciente_deberiaRetornar400CuandoEmailInvalido() throws Exception {
        PacienteCreateCommand invalidCommand = new PacienteCreateCommand();
        invalidCommand.setNombreCompleto("Maria Rodriguez");
        invalidCommand.setDocumentoIdentidad("001-1234567-8");
        invalidCommand.setTelefono("809-555-9876");
        invalidCommand.setEmail("email-invalido");

        mockMvc.perform(post("/api/v1/pacientes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalidCommand)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void listarPacientes_deberiaRetornar200() throws Exception {
        List<PacienteResponse> pacientes = Arrays.asList(
                pacienteResponse,
                createSamplePaciente(2L, "Carlos Mejia", "002-7654321-9")
        );
        when(pacienteHandler.listarTodos()).thenReturn(pacientes);

        mockMvc.perform(get("/api/v1/pacientes")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[1].id").value(2));

        verify(pacienteHandler, times(1)).listarTodos();
    }

    @Test
    void listarPacientes_deberiaRetornarListaVacia() throws Exception {
        when(pacienteHandler.listarTodos()).thenReturn(List.of());

        mockMvc.perform(get("/api/v1/pacientes")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(0));
    }

    @Test
    void obtenerPaciente_deberiaRetornar200() throws Exception {
        when(pacienteHandler.obtenerPorId(1L)).thenReturn(pacienteResponse);

        mockMvc.perform(get("/api/v1/pacientes/1")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.nombreCompleto").value("Maria Rodriguez"))
                .andExpect(jsonPath("$.documentoIdentidad").value("001-1234567-8"))
                .andExpect(jsonPath("$.fechaNacimiento").value("1990-05-15"));

        verify(pacienteHandler, times(1)).obtenerPorId(1L);
    }

    @Test
    void obtenerPaciente_deberiaRetornar404CuandoNoExiste() throws Exception {
        when(pacienteHandler.obtenerPorId(999L)).thenThrow(new IllegalArgumentException("Paciente no encontrado con ID: 999"));

        mockMvc.perform(get("/api/v1/pacientes/999")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }

    @Test
    void actualizarPaciente_deberiaRetornar200() throws Exception {
        PacienteResponse updatedResponse = new PacienteResponse();
        updatedResponse.setId(1L);
        updatedResponse.setNombreCompleto("Maria Rodriguez Actualizada");
        updatedResponse.setDocumentoIdentidad("001-1234567-8");
        updatedResponse.setTelefono("809-555-4321");
        updatedResponse.setEmail("maria.actualizada@gmail.com");
        updatedResponse.setFechaNacimiento("1990-05-15");

        when(pacienteHandler.actualizar(eq(1L), any(PacienteUpdateCommand.class))).thenReturn(updatedResponse);

        mockMvc.perform(put("/api/v1/pacientes/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updateCommand)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nombreCompleto").value("Maria Rodriguez Actualizada"));

        verify(pacienteHandler, times(1)).actualizar(eq(1L), any(PacienteUpdateCommand.class));
    }

    @Test
    void actualizarPaciente_deberiaRetornar400CuandoCamposObligatoriosFaltan() throws Exception {
        PacienteUpdateCommand invalidCommand = new PacienteUpdateCommand();
        invalidCommand.setNombreCompleto("");
        invalidCommand.setTelefono("");
        invalidCommand.setEmail("");

        mockMvc.perform(put("/api/v1/pacientes/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalidCommand)))
                .andExpect(status().isBadRequest());

        verify(pacienteHandler, never()).actualizar(anyLong(), any());
    }

    @Test
    void actualizarPaciente_deberiaRetornar400CuandoEmailInvalido() throws Exception {
        PacienteUpdateCommand invalidCommand = new PacienteUpdateCommand();
        invalidCommand.setNombreCompleto("Maria Rodriguez");
        invalidCommand.setTelefono("809-555-4321");
        invalidCommand.setEmail("no-es-email");

        mockMvc.perform(put("/api/v1/pacientes/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalidCommand)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void eliminarPaciente_deberiaRetornar204() throws Exception {
        doNothing().when(pacienteHandler).eliminar(1L);

        mockMvc.perform(delete("/api/v1/pacientes/1"))
                .andExpect(status().isNoContent());

        verify(pacienteHandler, times(1)).eliminar(1L);
    }

    @Test
    void eliminarPaciente_deberiaRetornar404CuandoNoExiste() throws Exception {
        doThrow(new IllegalArgumentException("Paciente no encontrado con ID: 999")).when(pacienteHandler).eliminar(999L);

        mockMvc.perform(delete("/api/v1/pacientes/999"))
                .andExpect(status().isNotFound());
    }

    @Test
    void crearPaciente_deberiaRetornar400CuandoDocumentoInvalido() throws Exception {
        PacienteCreateCommand invalidCommand = new PacienteCreateCommand();
        invalidCommand.setNombreCompleto("Maria Rodriguez");
        invalidCommand.setDocumentoIdentidad("123");
        invalidCommand.setTelefono("809-555-9876");
        invalidCommand.setEmail("maria.rodriguez@gmail.com");

        mockMvc.perform(post("/api/v1/pacientes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalidCommand)))
                .andExpect(status().isBadRequest());
    }

    private PacienteResponse createSamplePaciente(Long id, String nombre, String documento) {
        PacienteResponse response = new PacienteResponse();
        response.setId(id);
        response.setNombreCompleto(nombre);
        response.setDocumentoIdentidad(documento);
        response.setTelefono("809-555-0000");
        response.setEmail("test@medisalud.com");
        response.setFechaNacimiento("1985-01-01");
        return response;
    }
}