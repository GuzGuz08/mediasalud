package com.gestioncitas.medisalud.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.gestioncitas.medisalud.application.dto.MedicoResponse;
import com.gestioncitas.medisalud.application.dto.command.MedicoCreateCommand;
import com.gestioncitas.medisalud.application.dto.command.MedicoUpdateCommand;
import com.gestioncitas.medisalud.application.handler.MedicoHandler;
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
class MedicoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private MedicoHandler medicoHandler;

    private MedicoResponse medicoResponse;
    private MedicoCreateCommand createCommand;
    private MedicoUpdateCommand updateCommand;

    @BeforeEach
    void setUp() {
        medicoResponse = new MedicoResponse();
        medicoResponse.setId(1L);
        medicoResponse.setNombreCompleto("Dr. Juan Perez");
        medicoResponse.setEspecialidad("Cardiologia");
        medicoResponse.setTelefono("809-555-1234");
        medicoResponse.setEmail("juan.perez@medisalud.com");

        createCommand = new MedicoCreateCommand();
        createCommand.setNombreCompleto("Dr. Juan Perez");
        createCommand.setEspecialidad("Cardiologia");
        createCommand.setTelefono("809-555-1234");
        createCommand.setEmail("juan.perez@medisalud.com");

        updateCommand = new MedicoUpdateCommand();
        updateCommand.setNombreCompleto("Dr. Juan Perez Actualizado");
        updateCommand.setEspecialidad("Cardiologia");
        updateCommand.setTelefono("809-555-5678");
        updateCommand.setEmail("juan.perez@medisalud.com");
    }

    @Test
    void crearMedico_deberiaRetornar201() throws Exception {
        when(medicoHandler.registrar(any(MedicoCreateCommand.class))).thenReturn(medicoResponse);

        MvcResult result = mockMvc.perform(post("/api/v1/medicos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(createCommand)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.nombreCompleto").value("Dr. Juan Perez"))
                .andExpect(jsonPath("$.especialidad").value("Cardiologia"))
                .andExpect(jsonPath("$.telefono").value("809-555-1234"))
                .andExpect(jsonPath("$.email").value("juan.perez@medisalud.com"))
                .andReturn();

        verify(medicoHandler, times(1)).registrar(any(MedicoCreateCommand.class));
    }

    @Test
    void crearMedico_deberiaRetornar400CuandoCamposObligatoriosFaltan() throws Exception {
        MedicoCreateCommand invalidCommand = new MedicoCreateCommand();
        invalidCommand.setNombreCompleto("");
        invalidCommand.setEspecialidad("");

        mockMvc.perform(post("/api/v1/medicos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalidCommand)))
                .andExpect(status().isBadRequest());

        verify(medicoHandler, never()).registrar(any());
    }

    @Test
    void listarMedicos_deberiaRetornar200() throws Exception {
        List<MedicoResponse> medicos = Arrays.asList(
                medicoResponse,
                createSampleMedico(2L, "Dr. Maria Lopez", "Pediatria")
        );
        when(medicoHandler.listarTodos()).thenReturn(medicos);

        mockMvc.perform(get("/api/v1/medicos")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[1].id").value(2));

        verify(medicoHandler, times(1)).listarTodos();
    }

    @Test
    void listarMedicos_deberiaRetornarListaVacia() throws Exception {
        when(medicoHandler.listarTodos()).thenReturn(List.of());

        mockMvc.perform(get("/api/v1/medicos")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(0));
    }

    @Test
    void obtenerMedico_deberiaRetornar200() throws Exception {
        when(medicoHandler.obtenerPorId(1L)).thenReturn(medicoResponse);

        mockMvc.perform(get("/api/v1/medicos/1")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.nombreCompleto").value("Dr. Juan Perez"))
                .andExpect(jsonPath("$.especialidad").value("Cardiologia"));

        verify(medicoHandler, times(1)).obtenerPorId(1L);
    }

    @Test
    void obtenerMedico_deberiaRetornar404CuandoNoExiste() throws Exception {
        when(medicoHandler.obtenerPorId(999L)).thenThrow(new IllegalArgumentException("Medico no encontrado con ID: 999"));

        mockMvc.perform(get("/api/v1/medicos/999")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }

    @Test
    void actualizarMedico_deberiaRetornar200() throws Exception {
        MedicoResponse updatedResponse = new MedicoResponse();
        updatedResponse.setId(1L);
        updatedResponse.setNombreCompleto("Dr. Juan Perez Actualizado");
        updatedResponse.setEspecialidad("Cardiologia");
        updatedResponse.setTelefono("809-555-5678");
        updatedResponse.setEmail("juan.perez@medisalud.com");

        when(medicoHandler.actualizar(eq(1L), any(MedicoUpdateCommand.class))).thenReturn(updatedResponse);

        mockMvc.perform(put("/api/v1/medicos/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updateCommand)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nombreCompleto").value("Dr. Juan Perez Actualizado"));

        verify(medicoHandler, times(1)).actualizar(eq(1L), any(MedicoUpdateCommand.class));
    }

    @Test
    void actualizarMedico_deberiaRetornar400CuandoCamposObligatoriosFaltan() throws Exception {
        MedicoUpdateCommand invalidCommand = new MedicoUpdateCommand();
        invalidCommand.setNombreCompleto("");
        invalidCommand.setEspecialidad("");

        mockMvc.perform(put("/api/v1/medicos/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalidCommand)))
                .andExpect(status().isBadRequest());

        verify(medicoHandler, never()).actualizar(anyLong(), any());
    }

    @Test
    void eliminarMedico_deberiaRetornar204() throws Exception {
        doNothing().when(medicoHandler).eliminar(1L);

        mockMvc.perform(delete("/api/v1/medicos/1"))
                .andExpect(status().isNoContent());

        verify(medicoHandler, times(1)).eliminar(1L);
    }

    @Test
    void eliminarMedico_deberiaRetornar404CuandoNoExiste() throws Exception {
        doThrow(new IllegalArgumentException("Medico no encontrado con ID: 999")).when(medicoHandler).eliminar(999L);

        mockMvc.perform(delete("/api/v1/medicos/999"))
                .andExpect(status().isNotFound());
    }

    @Test
    void crearMedico_deberiaRetornar400CuandoNombreInvalido() throws Exception {
        MedicoCreateCommand invalidCommand = new MedicoCreateCommand();
        invalidCommand.setNombreCompleto("Dr");
        invalidCommand.setEspecialidad("Cardiologia");

        mockMvc.perform(post("/api/v1/medicos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalidCommand)))
                .andExpect(status().isBadRequest());
    }

    private MedicoResponse createSampleMedico(Long id, String nombre, String especialidad) {
        MedicoResponse response = new MedicoResponse();
        response.setId(id);
        response.setNombreCompleto(nombre);
        response.setEspecialidad(especialidad);
        response.setTelefono("809-555-0000");
        response.setEmail("test@medisalud.com");
        return response;
    }
}