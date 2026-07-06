package com.gestioncitas.medisalud.application.service;

import com.gestioncitas.medisalud.application.dto.query.CitaFiltroQuery;
import com.gestioncitas.medisalud.application.dto.query.DisponibilidadQuery;
import com.gestioncitas.medisalud.application.service.CitaConsultaApplicationService;
import com.gestioncitas.medisalud.domain.model.Cita;
import com.gestioncitas.medisalud.domain.model.EstadoCita;
import com.gestioncitas.medisalud.domain.model.FranjaDisponible;
import com.gestioncitas.medisalud.domain.service.CitaDomainService;
import com.gestioncitas.medisalud.domain.service.DisponibilidadDomainService;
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
class CitaConsultaApplicationServiceTest {

    @Mock
    private CitaDomainService citaDomainService;

    @Mock
    private DisponibilidadDomainService disponibilidadDomainService;

    private CitaConsultaApplicationService citaConsultaService;

    @BeforeEach
    void setUp() {
        citaConsultaService = new CitaConsultaApplicationService(citaDomainService, disponibilidadDomainService);
    }

    @Test
    void obtenerDisponibles_deberiaLlamarDisponibilidadDomainService() {
        Long medicoId = 1L;
        LocalDateTime fechaInicio = LocalDateTime.of(2026, 7, 10, 8, 0);
        LocalDateTime fechaFin = LocalDateTime.of(2026, 7, 10, 18, 0);

        DisponibilidadQuery query = new DisponibilidadQuery();
        query.setMedicoId(medicoId);
        query.setFechaInicio(fechaInicio);
        query.setFechaFin(fechaFin);

        when(disponibilidadDomainService.obtenerDisponibles(medicoId, fechaInicio, fechaFin))
                .thenReturn(List.of());

        List<FranjaDisponible> resultado = citaConsultaService.obtenerDisponibles(query);

        assertNotNull(resultado);
        verify(disponibilidadDomainService, times(1)).obtenerDisponibles(medicoId, fechaInicio, fechaFin);
    }

    @Test
    void obtenerDisponibles_deberiaRetornarFranjas() {
        Long medicoId = 1L;
        LocalDateTime fechaInicio = LocalDateTime.of(2026, 7, 10, 8, 0);
        LocalDateTime fechaFin = LocalDateTime.of(2026, 7, 10, 9, 0);

        DisponibilidadQuery query = new DisponibilidadQuery();
        query.setMedicoId(medicoId);
        query.setFechaInicio(fechaInicio);
        query.setFechaFin(fechaFin);

        FranjaDisponible franja = new FranjaDisponible(fechaInicio, fechaInicio.plusMinutes(30));
        when(disponibilidadDomainService.obtenerDisponibles(medicoId, fechaInicio, fechaFin))
                .thenReturn(List.of(franja));

        List<FranjaDisponible> resultado = citaConsultaService.obtenerDisponibles(query);

        assertEquals(1, resultado.size());
        assertEquals(franja, resultado.get(0));
    }

    @Test
    void listarConFiltros_sinFiltros_deberiaRetornarTodas() {
        List<Cita> citas = List.of(new Cita(), new Cita());
        when(citaDomainService.listarTodos()).thenReturn(citas);

        CitaFiltroQuery filtro = new CitaFiltroQuery();

        List<Cita> resultado = citaConsultaService.listarConFiltros(filtro);

        assertEquals(2, resultado.size());
    }

    @Test
    void listarConFiltros_porMedico_deberiaFiltrar() {
        Cita cita1 = new Cita();
        cita1.setMedicoId(1L);
        Cita cita2 = new Cita();
        cita2.setMedicoId(2L);

        when(citaDomainService.listarTodos()).thenReturn(List.of(cita1, cita2));

        CitaFiltroQuery filtro = new CitaFiltroQuery();
        filtro.setMedicoId(1L);

        List<Cita> resultado = citaConsultaService.listarConFiltros(filtro);

        assertEquals(1, resultado.size());
        assertEquals(1L, resultado.get(0).getMedicoId());
    }

    @Test
    void listarConFiltros_porPaciente_deberiaFiltrar() {
        Cita cita1 = new Cita();
        cita1.setPacienteId(1L);
        Cita cita2 = new Cita();
        cita2.setPacienteId(2L);

        when(citaDomainService.listarTodos()).thenReturn(List.of(cita1, cita2));

        CitaFiltroQuery filtro = new CitaFiltroQuery();
        filtro.setPacienteId(1L);

        List<Cita> resultado = citaConsultaService.listarConFiltros(filtro);

        assertEquals(1, resultado.size());
        assertEquals(1L, resultado.get(0).getPacienteId());
    }

    @Test
    void listarConFiltros_porEstado_deberiaFiltrar() {
        Cita cita1 = new Cita();
        cita1.setEstado(EstadoCita.PROGRAMADA);
        Cita cita2 = new Cita();
        cita2.setEstado(EstadoCita.CANCELADA);

        when(citaDomainService.listarTodos()).thenReturn(List.of(cita1, cita2));

        CitaFiltroQuery filtro = new CitaFiltroQuery();
        filtro.setEstado("PROGRAMADA");

        List<Cita> resultado = citaConsultaService.listarConFiltros(filtro);

        assertEquals(1, resultado.size());
        assertEquals(EstadoCita.PROGRAMADA, resultado.get(0).getEstado());
    }

    @Test
    void listarConFiltros_porFechaInicio_deberiaFiltrar() {
        Cita cita1 = new Cita();
        cita1.setFechaHora(LocalDateTime.of(2026, 7, 10, 10, 0));
        Cita cita2 = new Cita();
        cita2.setFechaHora(LocalDateTime.of(2026, 7, 12, 10, 0));

        when(citaDomainService.listarTodos()).thenReturn(List.of(cita1, cita2));

        CitaFiltroQuery filtro = new CitaFiltroQuery();
        filtro.setFechaInicio(LocalDateTime.of(2026, 7, 11, 0, 0));

        List<Cita> resultado = citaConsultaService.listarConFiltros(filtro);

        assertEquals(1, resultado.size());
    }

    @Test
    void listarConFiltros_porFechaFin_deberiaFiltrar() {
        Cita cita1 = new Cita();
        cita1.setFechaHora(LocalDateTime.of(2026, 7, 10, 10, 0));
        Cita cita2 = new Cita();
        cita2.setFechaHora(LocalDateTime.of(2026, 7, 12, 10, 0));

        when(citaDomainService.listarTodos()).thenReturn(List.of(cita1, cita2));

        CitaFiltroQuery filtro = new CitaFiltroQuery();
        filtro.setFechaFin(LocalDateTime.of(2026, 7, 11, 0, 0));

        List<Cita> resultado = citaConsultaService.listarConFiltros(filtro);

        assertEquals(1, resultado.size());
    }

    @Test
    void listarConFiltros_sinCitas_deberiaRetornarListaVacia() {
        when(citaDomainService.listarTodos()).thenReturn(List.of());

        CitaFiltroQuery filtro = new CitaFiltroQuery();

        List<Cita> resultado = citaConsultaService.listarConFiltros(filtro);

        assertTrue(resultado.isEmpty());
    }

    @Test
    void listarConFiltros_multiplesFiltros_deberiaAplicarTodos() {
        Cita cita1 = new Cita();
        cita1.setMedicoId(1L);
        cita1.setPacienteId(1L);
        cita1.setEstado(EstadoCita.PROGRAMADA);
        cita1.setFechaHora(LocalDateTime.of(2026, 7, 10, 10, 0));

        Cita cita2 = new Cita();
        cita2.setMedicoId(2L);
        cita2.setPacienteId(1L);
        cita2.setEstado(EstadoCita.PROGRAMADA);
        cita2.setFechaHora(LocalDateTime.of(2026, 7, 10, 10, 0));

        when(citaDomainService.listarTodos()).thenReturn(List.of(cita1, cita2));

        CitaFiltroQuery filtro = new CitaFiltroQuery();
        filtro.setMedicoId(1L);
        filtro.setPacienteId(1L);
        filtro.setEstado("PROGRAMADA");

        List<Cita> resultado = citaConsultaService.listarConFiltros(filtro);

        assertEquals(1, resultado.size());
        assertEquals(1L, resultado.get(0).getMedicoId());
    }
}