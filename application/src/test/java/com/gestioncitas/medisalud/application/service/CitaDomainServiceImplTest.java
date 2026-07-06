package com.gestioncitas.medisalud.application.service;

import com.gestioncitas.medisalud.domain.model.Cita;
import com.gestioncitas.medisalud.domain.model.EstadoCita;
import com.gestioncitas.medisalud.domain.port.CitaCommandPort;
import com.gestioncitas.medisalud.domain.port.CitaQueryPort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
class CitaDomainServiceImplTest {

    @Mock
    private CitaQueryPort citaQueryPort;

    @Mock
    private CitaCommandPort citaCommandPort;

    private CitaDomainServiceImpl citaDomainService;

    @BeforeEach
    void setUp() {
        citaDomainService = new CitaDomainServiceImpl(citaQueryPort, citaCommandPort);
    }

    @Test
    void registrar_deberiaLlamarCommandPort() {
        Cita cita = new Cita();
        cita.setPacienteId(1L);
        cita.setMedicoId(1L);
        cita.setFechaHora(LocalDateTime.of(2026, 7, 10, 10, 0));

        when(citaCommandPort.create(any(Cita.class))).thenReturn(cita);

        Cita resultado = citaDomainService.registrar(cita);

        assertEquals(cita, resultado);
        verify(citaCommandPort, times(1)).create(cita);
    }

    @Test
    void actualizar_deberiaLlamarCommandPort() {
        Cita cita = new Cita();
        cita.setId(1L);
        cita.setPacienteId(1L);
        cita.setMedicoId(1L);
        cita.setFechaHora(LocalDateTime.of(2026, 7, 10, 10, 0));

        when(citaCommandPort.update(any(Cita.class))).thenReturn(cita);

        Cita resultado = citaDomainService.actualizar(cita);

        assertEquals(cita, resultado);
        verify(citaCommandPort, times(1)).update(cita);
    }

    @Test
    void eliminar_deberiaLlamarCommandPort() {
        Long id = 1L;

        citaDomainService.eliminar(id);

        verify(citaCommandPort, times(1)).deleteById(id);
    }

    @Test
    void obtenerPorId_deberiaRetornarCita() {
        Long id = 1L;
        Cita cita = new Cita();
        cita.setId(id);

        when(citaQueryPort.findById(id)).thenReturn(Optional.of(cita));

        Cita resultado = citaDomainService.obtenerPorId(id);

        assertEquals(cita, resultado);
        verify(citaQueryPort, times(1)).findById(id);
    }

    @Test
    void obtenerPorId_noExiste_deberiaLanzarExcepcion() {
        Long id = 999L;

        when(citaQueryPort.findById(id)).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> {
            citaDomainService.obtenerPorId(id);
        });
    }

    @Test
    void listarTodos_deberiaRetornarLista() {
        List<Cita> citas = List.of(new Cita(), new Cita());

        when(citaQueryPort.findAll()).thenReturn(citas);

        List<Cita> resultado = citaDomainService.listarTodos();

        assertEquals(2, resultado.size());
        verify(citaQueryPort, times(1)).findAll();
    }

    @Test
    void listarTodos_vacia_deberiaRetornarListaVacia() {
        when(citaQueryPort.findAll()).thenReturn(List.of());

        List<Cita> resultado = citaDomainService.listarTodos();

        assertTrue(resultado.isEmpty());
    }

    @Test
    void listarPorPaciente_deberiaRetornarCitas() {
        Long pacienteId = 1L;
        List<Cita> citas = List.of(new Cita());

        when(citaQueryPort.findByPacienteId(pacienteId)).thenReturn(citas);

        List<Cita> resultado = citaDomainService.listarPorPaciente(pacienteId);

        assertEquals(1, resultado.size());
        verify(citaQueryPort, times(1)).findByPacienteId(pacienteId);
    }

    @Test
    void listarPorMedico_deberiaRetornarCitas() {
        Long medicoId = 1L;
        List<Cita> citas = List.of(new Cita());

        when(citaQueryPort.findByMedicoId(medicoId)).thenReturn(citas);

        List<Cita> resultado = citaDomainService.listarPorMedico(medicoId);

        assertEquals(1, resultado.size());
        verify(citaQueryPort, times(1)).findByMedicoId(medicoId);
    }

    @Test
    void cancelar_deberiaCambiarEstadoACANCELADA() {
        Long id = 1L;
        Cita cita = new Cita();
        cita.setId(id);
        cita.setEstado(EstadoCita.PROGRAMADA);

        when(citaQueryPort.findById(id)).thenReturn(Optional.of(cita));
        when(citaCommandPort.update(any(Cita.class))).thenReturn(cita);

        Cita resultado = citaDomainService.cancelar(id);

        assertEquals(EstadoCita.CANCELADA, resultado.getEstado());
        verify(citaQueryPort, times(1)).findById(id);
        verify(citaCommandPort, times(1)).update(cita);
    }

    @Test
    void cancelar_noExiste_deberiaLanzarExcepcion() {
        Long id = 999L;

        when(citaQueryPort.findById(id)).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> {
            citaDomainService.cancelar(id);
        });
    }

    @Test
    void confirmar_deberiaCambiarEstadoACONFIRMADA() {
        Long id = 1L;
        Cita cita = new Cita();
        cita.setId(id);
        cita.setEstado(EstadoCita.PROGRAMADA);

        when(citaQueryPort.findById(id)).thenReturn(Optional.of(cita));
        when(citaCommandPort.update(any(Cita.class))).thenReturn(cita);

        Cita resultado = citaDomainService.confirmar(id);

        assertEquals(EstadoCita.CONFIRMADA, resultado.getEstado());
        verify(citaQueryPort, times(1)).findById(id);
        verify(citaCommandPort, times(1)).update(cita);
    }

    @Test
    void confirmar_noExiste_deberiaLanzarExcepcion() {
        Long id = 999L;

        when(citaQueryPort.findById(id)).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> {
            citaDomainService.confirmar(id);
        });
    }
}