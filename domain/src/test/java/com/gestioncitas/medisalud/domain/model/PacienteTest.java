package com.gestioncitas.medisalud.domain.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class PacienteTest {

    @Test
    void crearPacienteValido_deberiaCrearExitosamente() {
        Paciente paciente = new Paciente();
        paciente.setNombreCompleto("Juan Pérez García");
        paciente.setDocumentoIdentidad("4021234567");
        paciente.setTelefono("8095551234");
        paciente.setEmail("juan.perez@correo.com");
        paciente.setFechaNacimiento("1990-05-15");
        
        assertDoesNotThrow(() -> paciente.validar());
    }

    @ParameterizedTest
    @ValueSource(strings = {"Juan Pérez García", "María García López", "Carlos Rodríguez"})
    void crearPacienteConNombreValido_deberiaPasarValidacion(String nombre) {
        Paciente paciente = new Paciente();
        paciente.setNombreCompleto(nombre);
        paciente.setDocumentoIdentidad("4021234567");
        paciente.setTelefono("8095551234");
        paciente.setEmail("juan@correo.com");
        
        assertDoesNotThrow(() -> paciente.validar());
    }

    @Test
    void crearPacienteConNombreInvalido_deberiaLanzarExcepcion() {
        Paciente paciente = new Paciente();
        paciente.setNombreCompleto("Jo");
        paciente.setDocumentoIdentidad("4021234567");
        paciente.setTelefono("8095551234");
        paciente.setEmail("juan@correo.com");
        
        assertThrows(IllegalArgumentException.class, () -> paciente.validar());
    }

    @Test
    void crearPacienteConNombreVacio_deberiaLanzarExcepcion() {
        Paciente paciente = new Paciente();
        paciente.setNombreCompleto("");
        paciente.setDocumentoIdentidad("4021234567");
        paciente.setTelefono("8095551234");
        paciente.setEmail("juan@correo.com");
        
        assertThrows(IllegalArgumentException.class, () -> paciente.validar());
    }

    @Test
    void crearPacienteConNombreNulo_deberiaLanzarExcepcion() {
        Paciente paciente = new Paciente();
        paciente.setDocumentoIdentidad("4021234567");
        paciente.setTelefono("8095551234");
        paciente.setEmail("juan@correo.com");
        
        assertThrows(IllegalArgumentException.class, () -> paciente.validar());
    }

    @Test
    void crearPacienteSinDocumento_deberiaLanzarExcepcion() {
        Paciente paciente = new Paciente();
        paciente.setNombreCompleto("Juan Pérez García");
        paciente.setTelefono("8095551234");
        paciente.setEmail("juan@correo.com");
        
        assertThrows(IllegalArgumentException.class, () -> paciente.validar());
    }

    @Test
    void crearPacienteConDocumentoCorto_deberiaLanzarExcepcion() {
        Paciente paciente = new Paciente();
        paciente.setNombreCompleto("Juan Pérez García");
        paciente.setDocumentoIdentidad("123456");
        paciente.setTelefono("8095551234");
        paciente.setEmail("juan@correo.com");
        
        assertThrows(IllegalArgumentException.class, () -> paciente.validar());
    }

    @Test
    void crearPacienteSinTelefono_deberiaLanzarExcepcion() {
        Paciente paciente = new Paciente();
        paciente.setNombreCompleto("Juan Pérez García");
        paciente.setDocumentoIdentidad("4021234567");
        paciente.setEmail("juan@correo.com");
        
        assertThrows(IllegalArgumentException.class, () -> paciente.validar());
    }

    @Test
    void crearPacienteConTelefonoCorto_deberiaLanzarExcepcion() {
        Paciente paciente = new Paciente();
        paciente.setNombreCompleto("Juan Pérez García");
        paciente.setDocumentoIdentidad("4021234567");
        paciente.setTelefono("123456");
        paciente.setEmail("juan@correo.com");
        
        assertThrows(IllegalArgumentException.class, () -> paciente.validar());
    }

    @Test
    void crearPacienteConEmailValido_deberiaPasarValidacion() {
        Paciente paciente = new Paciente();
        paciente.setNombreCompleto("Juan Pérez García");
        paciente.setDocumentoIdentidad("4021234567");
        paciente.setTelefono("8095551234");
        paciente.setEmail("juan.perez@correo.com");
        
        assertDoesNotThrow(() -> paciente.validar());
    }

    @Test
    void crearPacienteConEmailInvalido_deberiaLanzarExcepcion() {
        Paciente paciente = new Paciente();
        paciente.setNombreCompleto("Juan Pérez García");
        paciente.setDocumentoIdentidad("4021234567");
        paciente.setTelefono("8095551234");
        paciente.setEmail("email-invalido");
        
        assertThrows(IllegalArgumentException.class, () -> paciente.validar());
    }
}