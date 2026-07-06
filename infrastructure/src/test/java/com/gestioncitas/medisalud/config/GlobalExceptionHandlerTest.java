package com.gestioncitas.medisalud.config;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;


class GlobalExceptionHandlerTest {

    private final GlobalExceptionHandler exceptionHandler = new GlobalExceptionHandler();

    @Test
    void handleIllegalArgument_noEncontrado_deberiaRetornar404() {
        IllegalArgumentException ex = new IllegalArgumentException("Médico no encontrado con ID: 1");

        ResponseEntity<Map<String, String>> response = exceptionHandler.handleIllegalArgument(ex);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("Médico no encontrado con ID: 1", response.getBody().get("error"));
    }

    @Test
    void handleIllegalArgument_pacienteNoEncontrado_deberiaRetornar404() {
        IllegalArgumentException ex = new IllegalArgumentException("Paciente no encontrado con ID: 5");

        ResponseEntity<Map<String, String>> response = exceptionHandler.handleIllegalArgument(ex);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("Paciente no encontrado con ID: 5", response.getBody().get("error"));
    }

    @Test
    void handleIllegalArgument_citaNoEncontrado_deberiaRetornar404() {
        IllegalArgumentException ex = new IllegalArgumentException("Cita no encontrado con ID: 10");

        ResponseEntity<Map<String, String>> response = exceptionHandler.handleIllegalArgument(ex);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("Cita no encontrado con ID: 10", response.getBody().get("error"));
    }

    @Test
    void handleIllegalArgument_duplicado_deberiaRetornar400() {
        IllegalArgumentException ex = new IllegalArgumentException("Ya existe un médico con el email: test@test.com");

        ResponseEntity<Map<String, String>> response = exceptionHandler.handleIllegalArgument(ex);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("Ya existe un médico con el email: test@test.com", response.getBody().get("error"));
    }

    @Test
    void handleIllegalArgument_dominio_deberiaRetornar400() {
        IllegalArgumentException ex = new IllegalArgumentException("El nombre es obligatorio");

        ResponseEntity<Map<String, String>> response = exceptionHandler.handleIllegalArgument(ex);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("El nombre es obligatorio", response.getBody().get("error"));
    }

    @Test
    void handleIllegalArgument_mensajeNull_deberiaRetornar400() {
        IllegalArgumentException ex = new IllegalArgumentException((String) null);

        ResponseEntity<Map<String, String>> response = exceptionHandler.handleIllegalArgument(ex);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertNotNull(response.getBody());
    }

    @Test
    void handleIllegalArgument_mensajeVacio_deberiaRetornar400() {
        IllegalArgumentException ex = new IllegalArgumentException("");

        ResponseEntity<Map<String, String>> response = exceptionHandler.handleIllegalArgument(ex);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertNotNull(response.getBody());
    }

    @Test
    void handleGeneral_deberiaRetornar500() {
        Exception ex = new RuntimeException("Error inesperado");

        ResponseEntity<Map<String, String>> response = exceptionHandler.handleGeneral(ex);

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertNotNull(response.getBody());
        assertTrue(response.getBody().get("error").contains("Error interno del servidor"));
        assertTrue(response.getBody().get("error").contains("Error inesperado"));
    }

    @Test
    void handleGeneral_conNullPointerException_deberiaRetornar500() {
        Exception ex = new NullPointerException("Referencia nula");

        ResponseEntity<Map<String, String>> response = exceptionHandler.handleGeneral(ex);

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertNotNull(response.getBody());
        assertTrue(response.getBody().get("error").contains("Error interno del servidor"));
    }

    @Test
    void handleGeneral_conExceptionGeneric_deberiaRetornar500() {
        Exception ex = new Exception("Error genérico");

        ResponseEntity<Map<String, String>> response = exceptionHandler.handleGeneral(ex);

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertNotNull(response.getBody());
        assertTrue(response.getBody().get("error").contains("Error interno del servidor"));
    }
}