package com.gestioncitas.medisalud.application.service;

import com.gestioncitas.medisalud.application.service.PacienteDomainServiceImpl;
import com.gestioncitas.medisalud.domain.model.Paciente;
import com.gestioncitas.medisalud.domain.port.PacienteCommandPort;
import com.gestioncitas.medisalud.domain.port.PacienteQueryPort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
class PacienteDomainServiceImplTest {

    @Mock
    private PacienteQueryPort pacienteQueryPort;

    @Mock
    private PacienteCommandPort pacienteCommandPort;

    private PacienteDomainServiceImpl pacienteDomainService;

    @BeforeEach
    void setUp() {
        pacienteDomainService = new PacienteDomainServiceImpl(pacienteQueryPort, pacienteCommandPort);
    }

    @Test
    void registrar_deberiaLlamarCommandPort() {
        Paciente paciente = new Paciente();
        paciente.setNombreCompleto("Maria Garcia");
        paciente.setDocumentoIdentidad("12345678");
        paciente.setEmail("maria@test.com");

        when(pacienteQueryPort.existsByDocumento("12345678")).thenReturn(false);
        when(pacienteCommandPort.create(any(Paciente.class))).thenReturn(paciente);

        Paciente resultado = pacienteDomainService.registrar(paciente);

        assertEquals(paciente, resultado);
        verify(pacienteCommandPort, times(1)).create(paciente);
    }

    @Test
    void registrar_documentoDuplicado_deberiaLanzarExcepcion() {
        Paciente paciente = new Paciente();
        paciente.setNombreCompleto("Maria Garcia");
        paciente.setDocumentoIdentidad("12345678");
        paciente.setEmail("maria@test.com");

        when(pacienteQueryPort.existsByDocumento("12345678")).thenReturn(true);

        assertThrows(IllegalArgumentException.class, () -> {
            pacienteDomainService.registrar(paciente);
        });

        verify(pacienteCommandPort, never()).create(any());
    }

    @Test
    void actualizar_deberiaLlamarCommandPort() {
        Paciente paciente = new Paciente();
        paciente.setId(1L);
        paciente.setNombreCompleto("Maria Garcia");
        paciente.setDocumentoIdentidad("12345678");

        when(pacienteQueryPort.findById(1L)).thenReturn(Optional.of(paciente));
        when(pacienteCommandPort.update(any(Paciente.class))).thenReturn(paciente);

        Paciente resultado = pacienteDomainService.actualizar(paciente);

        assertEquals(paciente, resultado);
        verify(pacienteCommandPort, times(1)).update(paciente);
    }

    @Test
    void actualizar_noExiste_deberiaLanzarExcepcion() {
        Paciente paciente = new Paciente();
        paciente.setId(999L);

        when(pacienteQueryPort.findById(999L)).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> {
            pacienteDomainService.actualizar(paciente);
        });

        verify(pacienteCommandPort, never()).update(any());
    }

    @Test
    void eliminar_deberiaLlamarCommandPort() {
        Long id = 1L;

        when(pacienteQueryPort.findById(id)).thenReturn(Optional.of(new Paciente()));

        pacienteDomainService.eliminar(id);

        verify(pacienteCommandPort, times(1)).deleteById(id);
    }

    @Test
    void eliminar_noExiste_deberiaLanzarExcepcion() {
        Long id = 999L;

        when(pacienteQueryPort.findById(id)).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> {
            pacienteDomainService.eliminar(id);
        });

        verify(pacienteCommandPort, never()).deleteById(any());
    }

    @Test
    void obtenerPorId_deberiaRetornarPaciente() {
        Long id = 1L;
        Paciente paciente = new Paciente();
        paciente.setId(id);

        when(pacienteQueryPort.findById(id)).thenReturn(Optional.of(paciente));

        Paciente resultado = pacienteDomainService.obtenerPorId(id);

        assertEquals(paciente, resultado);
    }

    @Test
    void obtenerPorId_noExiste_deberiaLanzarExcepcion() {
        Long id = 999L;

        when(pacienteQueryPort.findById(id)).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> {
            pacienteDomainService.obtenerPorId(id);
        });
    }

    @Test
    void listarTodos_deberiaRetornarLista() {
        List<Paciente> pacientes = List.of(new Paciente(), new Paciente());

        when(pacienteQueryPort.findAll()).thenReturn(pacientes);

        List<Paciente> resultado = pacienteDomainService.listarTodos();

        assertEquals(2, resultado.size());
    }

    @Test
    void listarTodos_vacia_deberiaRetornarListaVacia() {
        when(pacienteQueryPort.findAll()).thenReturn(List.of());

        List<Paciente> resultado = pacienteDomainService.listarTodos();

        assertTrue(resultado.isEmpty());
    }
}