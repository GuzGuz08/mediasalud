package com.gestioncitas.medisalud.domain.model;

import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;


class PenalizacionTest {

    @Test
    void crearPenalizacion_deberiaEstablecerEstadoACTIVA() {
        Penalizacion penalizacion = new Penalizacion();

        assertEquals("ACTIVA", penalizacion.getEstado());
    }

    @Test
    void crearPenalizacion_conParametros_deberiaEstablecerTodosLosCampos() {
        Long pacienteId = 1L;
        LocalDateTime fechaRegistro = LocalDateTime.of(2026, 7, 10, 10, 0);
        LocalDateTime fechaCitaOriginal = LocalDateTime.of(2026, 7, 12, 14, 0);

        Penalizacion penalizacion = new Penalizacion(pacienteId, fechaRegistro, fechaCitaOriginal);

        assertEquals(pacienteId, penalizacion.getPacienteId());
        assertEquals(fechaRegistro, penalizacion.getFechaRegistro());
        assertEquals(fechaCitaOriginal, penalizacion.getFechaHoraCitaOriginal());
        assertEquals("ACTIVA", penalizacion.getEstado());
    }

    @Test
    void setPacienteId_deberiaActualizarPacienteId() {
        Penalizacion penalizacion = new Penalizacion();
        penalizacion.setPacienteId(5L);

        assertEquals(5L, penalizacion.getPacienteId());
    }

    @Test
    void setFechaRegistro_deberiaActualizarFechaRegistro() {
        Penalizacion penalizacion = new Penalizacion();
        LocalDateTime nuevaFecha = LocalDateTime.of(2026, 8, 1, 12, 0);
        penalizacion.setFechaRegistro(nuevaFecha);

        assertEquals(nuevaFecha, penalizacion.getFechaRegistro());
    }

    @Test
    void setEstado_deberiaActualizarEstado() {
        Penalizacion penalizacion = new Penalizacion();
        penalizacion.setEstado("CANCELADA");

        assertEquals("CANCELADA", penalizacion.getEstado());
    }

    @Test
    void esReciente_penalizacionDeHoy_deberiaRetornarTrue() {
        LocalDateTime hoy = LocalDateTime.now();
        Penalizacion penalizacion = new Penalizacion(1L, hoy, hoy.plusDays(1));

        assertTrue(penalizacion.esReciente());
    }

    @Test
    void esReciente_penalizacionDeHace10Dias_deberiaRetornarTrue() {
        LocalDateTime hace10Dias = LocalDateTime.now().minusDays(10);
        Penalizacion penalizacion = new Penalizacion(1L, hace10Dias, hace10Dias.plusDays(1));

        assertTrue(penalizacion.esReciente());
    }

    @Test
    void esReciente_penalizacionDeHace29Dias_deberiaRetornarTrue() {
        LocalDateTime hace29Dias = LocalDateTime.now().minusDays(29);
        Penalizacion penalizacion = new Penalizacion(1L, hace29Dias, hace29Dias.plusDays(1));

        assertTrue(penalizacion.esReciente());
    }

    @Test
    void esReciente_penalizacionDeHace30Dias_deberiaRetornarFalse() {
        LocalDateTime hace30Dias = LocalDateTime.now().minusDays(30);
        Penalizacion penalizacion = new Penalizacion(1L, hace30Dias, hace30Dias.plusDays(1));

        assertFalse(penalizacion.esReciente());
    }

    @Test
    void esReciente_penalizacionDeHace60Dias_deberiaRetornarFalse() {
        LocalDateTime hace60Dias = LocalDateTime.now().minusDays(60);
        Penalizacion penalizacion = new Penalizacion(1L, hace60Dias, hace60Dias.plusDays(1));

        assertFalse(penalizacion.esReciente());
    }

    @Test
    void esReciente_penalizacionCANCELADA_deberiaRetornarFalse() {
        LocalDateTime hace10Dias = LocalDateTime.now().minusDays(10);
        Penalizacion penalizacion = new Penalizacion(1L, hace10Dias, hace10Dias.plusDays(1));
        penalizacion.setEstado("CANCELADA");

        assertFalse(penalizacion.esReciente());
    }

    @Test
    void esReciente_penalizacionSinFecha_deberiaLanzarExcepcion() {
        Penalizacion penalizacion = new Penalizacion();
        
        assertThrows(NullPointerException.class, () -> penalizacion.esReciente());
    }
}