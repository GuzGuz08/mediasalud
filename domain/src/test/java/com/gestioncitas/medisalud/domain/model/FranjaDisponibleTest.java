package com.gestioncitas.medisalud.domain.model;

import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;


class FranjaDisponibleTest {

    @Test
    void crearFranja_deberiaEstablecerInicioYFin() {
        LocalDateTime inicio = LocalDateTime.of(2026, 7, 10, 8, 0);
        LocalDateTime fin = LocalDateTime.of(2026, 7, 10, 8, 30);

        FranjaDisponible franja = new FranjaDisponible(inicio, fin);

        assertEquals(inicio, franja.getInicio());
        assertEquals(fin, franja.getFin());
    }

    @Test
    void setInicio_deberiaActualizarInicio() {
        FranjaDisponible franja = new FranjaDisponible(
            LocalDateTime.of(2026, 7, 10, 8, 0),
            LocalDateTime.of(2026, 7, 10, 8, 30)
        );

        LocalDateTime nuevoInicio = LocalDateTime.of(2026, 7, 10, 9, 0);
        franja.setInicio(nuevoInicio);

        assertEquals(nuevoInicio, franja.getInicio());
    }

    @Test
    void setFin_deberiaActualizarFin() {
        FranjaDisponible franja = new FranjaDisponible(
            LocalDateTime.of(2026, 7, 10, 8, 0),
            LocalDateTime.of(2026, 7, 10, 8, 30)
        );

        LocalDateTime nuevoFin = LocalDateTime.of(2026, 7, 10, 9, 0);
        franja.setFin(nuevoFin);

        assertEquals(nuevoFin, franja.getFin());
    }

    @Test
    void franja_deberiaTenerDuracion30Minutos() {
        LocalDateTime inicio = LocalDateTime.of(2026, 7, 10, 10, 0);
        LocalDateTime fin = LocalDateTime.of(2026, 7, 10, 10, 30);

        FranjaDisponible franja = new FranjaDisponible(inicio, fin);

        assertEquals(30, franja.getInicio().until(franja.getFin(), java.time.temporal.ChronoUnit.MINUTES));
    }

    @Test
    void franja_deberiaFuncionarConDistintosFechas() {
        LocalDateTime inicio = LocalDateTime.of(2026, 12, 25, 8, 0);
        LocalDateTime fin = LocalDateTime.of(2026, 12, 25, 13, 0);

        FranjaDisponible franja = new FranjaDisponible(inicio, fin);

        assertEquals(inicio, franja.getInicio());
        assertEquals(fin, franja.getFin());
        assertEquals(300, franja.getInicio().until(franja.getFin(), java.time.temporal.ChronoUnit.MINUTES));
    }

    @Test
    void franja_deberiaFuncionarConHora18_00() {
        LocalDateTime inicio = LocalDateTime.of(2026, 7, 10, 18, 0);
        LocalDateTime fin = LocalDateTime.of(2026, 7, 10, 18, 30);

        FranjaDisponible franja = new FranjaDisponible(inicio, fin);

        assertEquals(inicio, franja.getInicio());
        assertEquals(fin, franja.getFin());
    }
}