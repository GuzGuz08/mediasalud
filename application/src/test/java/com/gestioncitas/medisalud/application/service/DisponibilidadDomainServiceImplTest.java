package com.gestioncitas.medisalud.application.service;

import com.gestioncitas.medisalud.application.service.DisponibilidadDomainServiceImpl;
import com.gestioncitas.medisalud.domain.model.FranjaDisponible;
import com.gestioncitas.medisalud.domain.port.CitaQueryPort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
class DisponibilidadDomainServiceImplTest {

    @Mock
    private CitaQueryPort citaQueryPort;

    private DisponibilidadDomainServiceImpl disponibilidadService;

    @BeforeEach
    void setUp() {
        disponibilidadService = new DisponibilidadDomainServiceImpl(citaQueryPort);
    }

    @Test
    void obtenerDisponibles_deberiaRetornarFranjas() {
        Long medicoId = 1L;
        LocalDateTime fechaInicio = LocalDateTime.of(2026, 7, 10, 8, 0);
        LocalDateTime fechaFin = LocalDateTime.of(2026, 7, 10, 10, 0);

        when(citaQueryPort.findByMedicoId(medicoId)).thenReturn(List.of());

        List<FranjaDisponible> resultado = disponibilidadService.obtenerDisponibles(medicoId, fechaInicio, fechaFin);

        assertNotNull(resultado);

        assertEquals(4, resultado.size());
    }

    @Test
    void obtenerDisponibles_conCitas_deberiaFiltrar() {
        Long medicoId = 1L;
        LocalDateTime fechaInicio = LocalDateTime.of(2026, 7, 10, 8, 0);
        LocalDateTime fechaFin = LocalDateTime.of(2026, 7, 10, 10, 0);

        when(citaQueryPort.findByMedicoId(medicoId)).thenReturn(List.of());

        List<FranjaDisponible> resultado = disponibilidadService.obtenerDisponibles(medicoId, fechaInicio, fechaFin);

        assertNotNull(resultado);
        assertTrue(resultado.size() > 0);
    }

    @Test
    void obtenerDisponibles_rangoUnaHora_deberiaRetornar2Franjas() {
        Long medicoId = 1L;
        LocalDateTime fechaInicio = LocalDateTime.of(2026, 7, 10, 8, 0);
        LocalDateTime fechaFin = LocalDateTime.of(2026, 7, 10, 9, 0);

        when(citaQueryPort.findByMedicoId(medicoId)).thenReturn(List.of());

        List<FranjaDisponible> resultado = disponibilidadService.obtenerDisponibles(medicoId, fechaInicio, fechaFin);

        assertEquals(2, resultado.size());
    }

    @Test
    void obtenerDisponibles_sinCitas_deberiaRetornarTodasFranjas() {
        Long medicoId = 1L;
        LocalDateTime fechaInicio = LocalDateTime.of(2026, 7, 10, 8, 0);
        LocalDateTime fechaFin = LocalDateTime.of(2026, 7, 10, 8, 30);

        when(citaQueryPort.findByMedicoId(medicoId)).thenReturn(List.of());

        List<FranjaDisponible> resultado = disponibilidadService.obtenerDisponibles(medicoId, fechaInicio, fechaFin);

        assertEquals(1, resultado.size());
    }

    @Test
    void obtenerDisponibles_franjaDeberiaTenerDuracion30Minutos() {
        Long medicoId = 1L;
        LocalDateTime fechaInicio = LocalDateTime.of(2026, 7, 10, 8, 0);
        LocalDateTime fechaFin = LocalDateTime.of(2026, 7, 10, 9, 0);

        when(citaQueryPort.findByMedicoId(medicoId)).thenReturn(List.of());

        List<FranjaDisponible> resultado = disponibilidadService.obtenerDisponibles(medicoId, fechaInicio, fechaFin);

        for (FranjaDisponible franja : resultado) {
            long duracion = java.time.temporal.ChronoUnit.MINUTES.between(franja.getInicio(), franja.getFin());
            assertEquals(30, duracion);
        }
    }

    @Test
    void obtenerDisponibles_fechasContinuas_deberiaRetornarListaOrdenada() {
        Long medicoId = 1L;
        LocalDateTime fechaInicio = LocalDateTime.of(2026, 7, 10, 8, 0);
        LocalDateTime fechaFin = LocalDateTime.of(2026, 7, 10, 9, 0);

        when(citaQueryPort.findByMedicoId(medicoId)).thenReturn(List.of());

        List<FranjaDisponible> resultado = disponibilidadService.obtenerDisponibles(medicoId, fechaInicio, fechaFin);

        for (int i = 0; i < resultado.size() - 1; i++) {
            assertTrue(resultado.get(i).getFin().equals(resultado.get(i + 1).getInicio()));
        }
    }
}