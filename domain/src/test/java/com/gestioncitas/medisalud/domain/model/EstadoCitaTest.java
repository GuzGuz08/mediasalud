package com.gestioncitas.medisalud.domain.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


class EstadoCitaTest {

    @Test
    void valores_deberiaIncluirPROGRAMADA() {
        EstadoCita[] valores = EstadoCita.values();
        
        boolean found = false;
        for (EstadoCita estado : valores) {
            if (estado == EstadoCita.PROGRAMADA) {
                found = true;
                break;
            }
        }
        assertTrue(found);
    }

    @Test
    void valores_deberiaIncluirCONFIRMADA() {
        EstadoCita[] valores = EstadoCita.values();
        
        boolean found = false;
        for (EstadoCita estado : valores) {
            if (estado == EstadoCita.CONFIRMADA) {
                found = true;
                break;
            }
        }
        assertTrue(found);
    }

    @Test
    void valores_deberiaIncluirCANCELADA() {
        EstadoCita[] valores = EstadoCita.values();
        
        boolean found = false;
        for (EstadoCita estado : valores) {
            if (estado == EstadoCita.CANCELADA) {
                found = true;
                break;
            }
        }
        assertTrue(found);
    }

    @Test
    void valores_deberiaIncluirFINALIZADA() {
        EstadoCita[] valores = EstadoCita.values();
        
        boolean found = false;
        for (EstadoCita estado : valores) {
            if (estado == EstadoCita.FINALIZADA) {
                found = true;
                break;
            }
        }
        assertTrue(found);
    }

    @Test
    void totalValores_deberiaSer4() {
        assertEquals(4, EstadoCita.values().length);
    }

    @Test
    void valueOf_PROGRAMADA_deberiaRetornarPROGRAMADA() {
        assertEquals(EstadoCita.PROGRAMADA, EstadoCita.valueOf("PROGRAMADA"));
    }

    @Test
    void valueOf_CONFIRMADA_deberiaRetornarCONFIRMADA() {
        assertEquals(EstadoCita.CONFIRMADA, EstadoCita.valueOf("CONFIRMADA"));
    }

    @Test
    void valueOf_CANCELADA_deberiaRetornarCANCELADA() {
        assertEquals(EstadoCita.CANCELADA, EstadoCita.valueOf("CANCELADA"));
    }

    @Test
    void valueOf_FINALIZADA_deberiaRetornarFINALIZADA() {
        assertEquals(EstadoCita.FINALIZADA, EstadoCita.valueOf("FINALIZADA"));
    }

    @Test
    void valueOf_invalid_deberiaLanzarExcepcion() {
        assertThrows(IllegalArgumentException.class, () -> 
            EstadoCita.valueOf("INVALIDO")
        );
    }

    @Test
    void PROGRAMADA_deberiaTenerNombreCorrecto() {
        assertEquals("PROGRAMADA", EstadoCita.PROGRAMADA.name());
    }

    @Test
    void CONFIRMADA_deberiaTenerNombreCorrecto() {
        assertEquals("CONFIRMADA", EstadoCita.CONFIRMADA.name());
    }

    @Test
    void CANCELADA_deberiaTenerNombreCorrecto() {
        assertEquals("CANCELADA", EstadoCita.CANCELADA.name());
    }

    @Test
    void FINALIZADA_deberiaTenerNombreCorrecto() {
        assertEquals("FINALIZADA", EstadoCita.FINALIZADA.name());
    }

    @Test
    void estados_deberianSerInmutables() {
        EstadoCita estado = EstadoCita.PROGRAMADA;

        assertDoesNotThrow(() -> {
            String name = estado.name();
            assertEquals("PROGRAMADA", name);
        });
    }
}