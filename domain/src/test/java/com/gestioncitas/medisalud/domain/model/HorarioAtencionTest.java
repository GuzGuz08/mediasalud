package com.gestioncitas.medisalud.domain.model;

import org.junit.jupiter.api.Test;
import java.time.DayOfWeek;
import java.time.LocalTime;

import static org.junit.jupiter.api.Assertions.*;


class HorarioAtencionTest {

    @Test
    void esDiaNoAtencion_domingo_deberiaRetornarTrue() {
        assertTrue(HorarioAtencion.esDiaNoAtencion(DayOfWeek.SUNDAY));
    }

    @Test
    void esDiaNoAtencion_lunes_deberiaRetornarFalse() {
        assertFalse(HorarioAtencion.esDiaNoAtencion(DayOfWeek.MONDAY));
    }

    @Test
    void esDiaNoAtencion_viernes_deberiaRetornarFalse() {
        assertFalse(HorarioAtencion.esDiaNoAtencion(DayOfWeek.FRIDAY));
    }

    @Test
    void esDiaNoAtencion_sabado_deberiaRetornarFalse() {
        assertFalse(HorarioAtencion.esDiaNoAtencion(DayOfWeek.SATURDAY));
    }

    @Test
    void getMensajeNoAtencion_domingo_deberiaRetornarMensajeEspecifico() {
        String mensaje = HorarioAtencion.getMensajeNoAtencion(DayOfWeek.SUNDAY);
        assertEquals("No hay atención los domingos", mensaje);
    }

    @Test
    void getMensajeNoAtencion_otroDia_deberiaRetornarMensajeGenerico() {
        String mensaje = HorarioAtencion.getMensajeNoAtencion(DayOfWeek.WEDNESDAY);
        assertEquals("No hay atención en este día", mensaje);
    }

    @Test
    void estaEnHorarioAtencion_lunes_08_00_deberiaRetornarTrue() {
        assertTrue(HorarioAtencion.estaEnHorarioAtencion(DayOfWeek.MONDAY, LocalTime.of(8, 0)));
    }

    @Test
    void estaEnHorarioAtencion_lunes_18_00_deberiaRetornarTrue() {
        assertTrue(HorarioAtencion.estaEnHorarioAtencion(DayOfWeek.MONDAY, LocalTime.of(18, 0)));
    }

    @Test
    void estaEnHorarioAtencion_lunes_12_00_deberiaRetornarTrue() {
        assertTrue(HorarioAtencion.estaEnHorarioAtencion(DayOfWeek.MONDAY, LocalTime.of(12, 0)));
    }

    @Test
    void estaEnHorarioAtencion_lunes_07_59_deberiaRetornarFalse() {
        assertFalse(HorarioAtencion.estaEnHorarioAtencion(DayOfWeek.MONDAY, LocalTime.of(7, 59)));
    }

    @Test
    void estaEnHorarioAtencion_lunes_18_01_deberiaRetornarFalse() {
        assertFalse(HorarioAtencion.estaEnHorarioAtencion(DayOfWeek.MONDAY, LocalTime.of(18, 1)));
    }

    @Test
    void estaEnHorarioAtencion_sabado_08_00_deberiaRetornarTrue() {
        assertTrue(HorarioAtencion.estaEnHorarioAtencion(DayOfWeek.SATURDAY, LocalTime.of(8, 0)));
    }

    @Test
    void estaEnHorarioAtencion_sabado_13_00_deberiaRetornarTrue() {
        assertTrue(HorarioAtencion.estaEnHorarioAtencion(DayOfWeek.SATURDAY, LocalTime.of(13, 0)));
    }

    @Test
    void estaEnHorarioAtencion_sabado_10_00_deberiaRetornarTrue() {
        assertTrue(HorarioAtencion.estaEnHorarioAtencion(DayOfWeek.SATURDAY, LocalTime.of(10, 0)));
    }

    @Test
    void estaEnHorarioAtencion_sabado_07_59_deberiaRetornarFalse() {
        assertFalse(HorarioAtencion.estaEnHorarioAtencion(DayOfWeek.SATURDAY, LocalTime.of(7, 59)));
    }

    @Test
    void estaEnHorarioAtencion_sabado_13_01_deberiaRetornarFalse() {
        assertFalse(HorarioAtencion.estaEnHorarioAtencion(DayOfWeek.SATURDAY, LocalTime.of(13, 1)));
    }

    @Test
    void estaEnHorarioAtencion_domingo_siempre_deberiaRetornarFalse() {
        assertFalse(HorarioAtencion.estaEnHorarioAtencion(DayOfWeek.SUNDAY, LocalTime.of(8, 0)));
        assertFalse(HorarioAtencion.estaEnHorarioAtencion(DayOfWeek.SUNDAY, LocalTime.of(12, 0)));
        assertFalse(HorarioAtencion.estaEnHorarioAtencion(DayOfWeek.SUNDAY, LocalTime.of(18, 0)));
    }

    @Test
    void getHoraInicio_lunes_deberiaRetornar08_00() {
        assertEquals(LocalTime.of(8, 0), HorarioAtencion.getHoraInicio(DayOfWeek.MONDAY));
    }

    @Test
    void getHoraInicio_sabado_deberiaRetornar08_00() {
        assertEquals(LocalTime.of(8, 0), HorarioAtencion.getHoraInicio(DayOfWeek.SATURDAY));
    }

    @Test
    void getHoraFin_lunes_deberiaRetornar18_00() {
        assertEquals(LocalTime.of(18, 0), HorarioAtencion.getHoraFin(DayOfWeek.MONDAY));
    }

    @Test
    void getHoraFin_sabado_deberiaRetornar13_00() {
        assertEquals(LocalTime.of(13, 0), HorarioAtencion.getHoraFin(DayOfWeek.SATURDAY));
    }

    @Test
    void validarFranja30Minutos_hora_00_deberiaPasar() {
        assertDoesNotThrow(() -> HorarioAtencion.validarFranja30Minutos(LocalTime.of(8, 0)));
        assertDoesNotThrow(() -> HorarioAtencion.validarFranja30Minutos(LocalTime.of(12, 0)));
        assertDoesNotThrow(() -> HorarioAtencion.validarFranja30Minutos(LocalTime.of(18, 0)));
    }

    @Test
    void validarFranja30Minutos_hora_30_deberiaPasar() {
        assertDoesNotThrow(() -> HorarioAtencion.validarFranja30Minutos(LocalTime.of(8, 30)));
        assertDoesNotThrow(() -> HorarioAtencion.validarFranja30Minutos(LocalTime.of(12, 30)));
        assertDoesNotThrow(() -> HorarioAtencion.validarFranja30Minutos(LocalTime.of(17, 30)));
    }

    @Test
    void validarFranja30Minutos_hora_15_deberiaLanzarExcepcion() {
        assertThrows(IllegalArgumentException.class, () -> 
            HorarioAtencion.validarFranja30Minutos(LocalTime.of(8, 15))
        );
    }

    @Test
    void validarFranja30Minutos_hora_45_deberiaLanzarExcepcion() {
        assertThrows(IllegalArgumentException.class, () -> 
            HorarioAtencion.validarFranja30Minutos(LocalTime.of(12, 45))
        );
    }

    @Test
    void validarFranja30Minutos_mensaje_deberiaIndicarFranjas30Minutos() {
        try {
            HorarioAtencion.validarFranja30Minutos(LocalTime.of(10, 15));
            fail("Deberia lanzar excepcion");
        } catch (IllegalArgumentException e) {
            assertTrue(e.getMessage().contains("30 minutos"));
        }
    }
}