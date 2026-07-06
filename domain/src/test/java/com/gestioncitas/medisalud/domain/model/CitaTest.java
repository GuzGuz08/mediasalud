package com.gestioncitas.medisalud.domain.model;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.time.Month;

import static org.junit.jupiter.api.Assertions.*;

class CitaTest {

    @Test
    void crearCitaValida_deberiaCrearExitosamente() {
        Cita cita = new Cita();
        cita.setPacienteId(1L);
        cita.setMedicoId(1L);
        cita.setFechaHora(LocalDateTime.of(2026, Month.JULY, 10, 10, 0));
        
        assertDoesNotThrow(() -> cita.validar());
    }

    @Test
    void crearCitaConHoraValida_deberiaPasarValidacion() {
        Cita cita = new Cita();
        cita.setPacienteId(1L);
        cita.setMedicoId(1L);
        cita.setFechaHora(LocalDateTime.of(2027, Month.JULY, 6, 8, 0)); // Lunes 08:00 futuro
        
        assertDoesNotThrow(() -> cita.validar());
    }

    @Test
    void crearCitaConHora30_deberiaPasarValidacion() {
        Cita cita = new Cita();
        cita.setPacienteId(1L);
        cita.setMedicoId(1L);
        cita.setFechaHora(LocalDateTime.of(2027, Month.JULY, 6, 10, 30)); // Lunes 10:30 futuro
        
        assertDoesNotThrow(() -> cita.validar());
    }

    @Test
    void crearCitaEnDomingo_deberiaLanzarExcepcion() {
        Cita cita = new Cita();
        cita.setPacienteId(1L);
        cita.setMedicoId(1L);
        cita.setFechaHora(LocalDateTime.of(2027, Month.JULY, 4, 10, 0)); // Domingo 2027
        
        assertThrows(IllegalArgumentException.class, () -> cita.validar());
    }

    @Test
    void crearCitaFueraDeHorarioMañana_deberiaLanzarExcepcion() {
        Cita cita = new Cita();
        cita.setPacienteId(1L);
        cita.setMedicoId(1L);
        cita.setFechaHora(LocalDateTime.of(2026, Month.JULY, 6, 6, 0)); // Lunes 06:00
        
        assertThrows(IllegalArgumentException.class, () -> cita.validar());
    }

    @Test
    void crearCitaFueraDeHorarioNoche_deberiaLanzarExcepcion() {
        Cita cita = new Cita();
        cita.setPacienteId(1L);
        cita.setMedicoId(1L);
        cita.setFechaHora(LocalDateTime.of(2026, Month.JULY, 6, 19, 0)); // Lunes 19:00
        
        assertThrows(IllegalArgumentException.class, () -> cita.validar());
    }

    @Test
    void crearCitaSabadoFueraDeHorario_deberiaLanzarExcepcion() {
        Cita cita = new Cita();
        cita.setPacienteId(1L);
        cita.setMedicoId(1L);
        cita.setFechaHora(LocalDateTime.of(2026, Month.JULY, 11, 14, 0)); // Sábado 14:00
        
        assertThrows(IllegalArgumentException.class, () -> cita.validar());
    }

    @Test
    void crearCitaSabadoEnHorarioValido_deberiaPasarValidacion() {
        Cita cita = new Cita();
        cita.setPacienteId(1L);
        cita.setMedicoId(1L);
        cita.setFechaHora(LocalDateTime.of(2026, Month.JULY, 11, 10, 0)); // Sábado 10:00
        
        assertDoesNotThrow(() -> cita.validar());
    }

    @Test
    void crearCitaConFranjaInvalida_deberiaLanzarExcepcion() {
        Cita cita = new Cita();
        cita.setPacienteId(1L);
        cita.setMedicoId(1L);
        cita.setFechaHora(LocalDateTime.of(2026, Month.JULY, 6, 10, 15)); // 10:15 no es válido
        
        assertThrows(IllegalArgumentException.class, () -> cita.validar());
    }

    @Test
    void crearCitaEnPasado_deberiaLanzarExcepcion() {
        Cita cita = new Cita();
        cita.setPacienteId(1L);
        cita.setMedicoId(1L);
        cita.setFechaHora(LocalDateTime.of(2020, Month.JANUARY, 1, 10, 0));
        
        assertThrows(IllegalArgumentException.class, () -> cita.validar());
    }

    @Test
    void crearCitaSinPaciente_deberiaLanzarExcepcion() {
        Cita cita = new Cita();
        cita.setMedicoId(1L);
        cita.setFechaHora(LocalDateTime.of(2026, Month.JULY, 10, 10, 0));
        
        assertThrows(IllegalArgumentException.class, () -> cita.validar());
    }

    @Test
    void crearCitaSinMedico_deberiaLanzarExcepcion() {
        Cita cita = new Cita();
        cita.setPacienteId(1L);
        cita.setFechaHora(LocalDateTime.of(2026, Month.JULY, 10, 10, 0));
        
        assertThrows(IllegalArgumentException.class, () -> cita.validar());
    }

    @Test
    void crearCitaSinFecha_deberiaLanzarExcepcion() {
        Cita cita = new Cita();
        cita.setPacienteId(1L);
        cita.setMedicoId(1L);
        
        assertThrows(IllegalArgumentException.class, () -> cita.validar());
    }

    @Test
    void cancelarCitaProgramada_deberiaCambiarEstadoACancelada() {
        Cita cita = new Cita();
        cita.setPacienteId(1L);
        cita.setMedicoId(1L);
        cita.setFechaHora(LocalDateTime.of(2026, Month.JULY, 10, 10, 0));
        cita.validar();
        
        cita.cancelar();
        
        assertEquals(EstadoCita.CANCELADA, cita.getEstado());
        assertNotNull(cita.getFechaCancelacion());
    }

    @Test
    void cancelarCitaConfirmada_deberiaCambiarEstadoACancelada() {
        Cita cita = new Cita();
        cita.setPacienteId(1L);
        cita.setMedicoId(1L);
        cita.setFechaHora(LocalDateTime.of(2026, Month.JULY, 10, 10, 0));
        cita.validar();
        cita.confirmar();
        
        cita.cancelar();
        
        assertEquals(EstadoCita.CANCELADA, cita.getEstado());
    }

    @Test
    void cancelarCitaFinalizada_deberiaLanzarExcepcion() {
        Cita cita = new Cita();
        cita.setPacienteId(1L);
        cita.setMedicoId(1L);
        cita.setFechaHora(LocalDateTime.of(2026, Month.JULY, 10, 10, 0));
        cita.validar();
        cita.confirmar();
        cita.finalizar();
        
        assertThrows(IllegalStateException.class, () -> cita.cancelar());
    }

    @Test
    void confirmarCitaProgramada_deberiaCambiarEstadoAConfirmada() {
        Cita cita = new Cita();
        cita.setPacienteId(1L);
        cita.setMedicoId(1L);
        cita.setFechaHora(LocalDateTime.of(2026, Month.JULY, 10, 10, 0));
        cita.validar();
        
        cita.confirmar();
        
        assertEquals(EstadoCita.CONFIRMADA, cita.getEstado());
    }

    @Test
    void confirmarCitaCancelada_deberiaLanzarExcepcion() {
        Cita cita = new Cita();
        cita.setPacienteId(1L);
        cita.setMedicoId(1L);
        cita.setFechaHora(LocalDateTime.of(2026, Month.JULY, 10, 10, 0));
        cita.validar();
        cita.cancelar();
        
        assertThrows(IllegalStateException.class, () -> cita.confirmar());
    }

    @Test
    void finalizarCitaConfirmada_deberiaCambiarEstadoAFinalizada() {
        Cita cita = new Cita();
        cita.setPacienteId(1L);
        cita.setMedicoId(1L);
        cita.setFechaHora(LocalDateTime.of(2026, Month.JULY, 10, 10, 0));
        cita.validar();
        cita.confirmar();
        
        cita.finalizar();
        
        assertEquals(EstadoCita.FINALIZADA, cita.getEstado());
    }

    @Test
    void finalizarCitaProgramada_deberiaLanzarExcepcion() {
        Cita cita = new Cita();
        cita.setPacienteId(1L);
        cita.setMedicoId(1L);
        cita.setFechaHora(LocalDateTime.of(2026, Month.JULY, 10, 10, 0));
        cita.validar();
        
        assertThrows(IllegalStateException.class, () -> cita.finalizar());
    }
}