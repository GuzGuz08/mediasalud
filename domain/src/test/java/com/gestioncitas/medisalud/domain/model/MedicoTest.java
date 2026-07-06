package com.gestioncitas.medisalud.domain.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class MedicoTest {

    @Test
    void crearMedicoValido_deberiaCrearExitosamente() {
        Medico medico = new Medico();
        medico.setNombreCompleto("Dr. Juan Pérez");
        medico.setEspecialidad("Cardiología");
        medico.setTelefono("8095551234");
        medico.setEmail("juan.perez@medisalud.com");
        
        assertDoesNotThrow(() -> medico.validar());
    }

    @ParameterizedTest
    @ValueSource(strings = {"Dr. Juan Pérez", "María García López", "Carlos Rodríguez"})
    void crearMedicoConNombreValido_deberiaPasarValidacion(String nombre) {
        Medico medico = new Medico();
        medico.setNombreCompleto(nombre);
        medico.setEspecialidad("Medicina General");
        
        assertDoesNotThrow(() -> medico.validar());
    }

    @Test
    void crearMedicoConNombreInvalido_deberiaLanzarExcepcion() {
        Medico medico = new Medico();
        medico.setNombreCompleto("Jo");
        medico.setEspecialidad("Cardiología");
        
        assertThrows(IllegalArgumentException.class, () -> medico.validar());
    }

    @Test
    void crearMedicoConNombreVacio_deberiaLanzarExcepcion() {
        Medico medico = new Medico();
        medico.setNombreCompleto("");
        medico.setEspecialidad("Cardiología");
        
        assertThrows(IllegalArgumentException.class, () -> medico.validar());
    }

    @Test
    void crearMedicoConNombreNulo_deberiaLanzarExcepcion() {
        Medico medico = new Medico();
        medico.setEspecialidad("Cardiología");
        
        assertThrows(IllegalArgumentException.class, () -> medico.validar());
    }

    @Test
    void crearMedicoSinEspecialidad_deberiaLanzarExcepcion() {
        Medico medico = new Medico();
        medico.setNombreCompleto("Dr. Juan Pérez");
        
        assertThrows(IllegalArgumentException.class, () -> medico.validar());
    }

    @Test
    void crearMedicoSinEspecialidadVacia_deberiaLanzarExcepcion() {
        Medico medico = new Medico();
        medico.setNombreCompleto("Dr. Juan Pérez");
        medico.setEspecialidad("   ");
        
        assertThrows(IllegalArgumentException.class, () -> medico.validar());
    }

    @Test
    void crearMedicoConTelefonoValido_deberiaPasarValidacion() {
        Medico medico = new Medico();
        medico.setNombreCompleto("Dr. Juan Pérez");
        medico.setEspecialidad("Cardiología");
        medico.setTelefono("8095551234");
        
        assertDoesNotThrow(() -> medico.validar());
    }

    @Test
    void crearMedicoConTelefonoCorto_deberiaLanzarExcepcion() {
        Medico medico = new Medico();
        medico.setNombreCompleto("Dr. Juan Pérez");
        medico.setEspecialidad("Cardiología");
        medico.setTelefono("123456");
        
        assertThrows(IllegalArgumentException.class, () -> medico.validar());
    }

    @Test
    void crearMedicoSinTelefono_deberiaPasarValidacion() {
        Medico medico = new Medico();
        medico.setNombreCompleto("Dr. Juan Pérez");
        medico.setEspecialidad("Cardiología");
        
        assertDoesNotThrow(() -> medico.validar());
    }

    @Test
    void crearMedicoConEmailValido_deberiaPasarValidacion() {
        Medico medico = new Medico();
        medico.setNombreCompleto("Dr. Juan Pérez");
        medico.setEspecialidad("Cardiología");
        medico.setEmail("juan.perez@medisalud.com");
        
        assertDoesNotThrow(() -> medico.validar());
    }

    @Test
    void crearMedicoConEmailInvalido_deberiaLanzarExcepcion() {
        Medico medico = new Medico();
        medico.setNombreCompleto("Dr. Juan Pérez");
        medico.setEspecialidad("Cardiología");
        medico.setEmail("email-invalido");
        
        assertThrows(IllegalArgumentException.class, () -> medico.validar());
    }

    @Test
    void crearMedicoSinEmail_deberiaPasarValidacion() {
        Medico medico = new Medico();
        medico.setNombreCompleto("Dr. Juan Pérez");
        medico.setEspecialidad("Cardiología");
        
        assertDoesNotThrow(() -> medico.validar());
    }

    @Test
    void medicoConNombreLargo_deberiaLanzarExcepcion() {
        Medico medico = new Medico();
        medico.setNombreCompleto("Dr. " + "A".repeat(100));
        medico.setEspecialidad("Cardiología");
        
        assertThrows(IllegalArgumentException.class, () -> medico.validar());
    }
}