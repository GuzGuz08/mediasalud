package com.gestioncitas.medisalud.application.service;

import com.gestioncitas.medisalud.application.service.MedicoDomainServiceImpl;
import com.gestioncitas.medisalud.domain.model.Medico;
import com.gestioncitas.medisalud.domain.port.MedicoCommandPort;
import com.gestioncitas.medisalud.domain.port.MedicoQueryPort;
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
class MedicoDomainServiceImplTest {

    @Mock
    private MedicoQueryPort medicoQueryPort;

    @Mock
    private MedicoCommandPort medicoCommandPort;

    private MedicoDomainServiceImpl medicoDomainService;

    @BeforeEach
    void setUp() {
        medicoDomainService = new MedicoDomainServiceImpl(medicoQueryPort, medicoCommandPort);
    }

    @Test
    void registrar_deberiaLlamarCommandPort() {
        Medico medico = new Medico();
        medico.setNombreCompleto("Dr. Juan Perez");
        medico.setEspecialidad("Cardiologia");
        medico.setEmail("juan@test.com");

        when(medicoQueryPort.existsByEmail("juan@test.com")).thenReturn(false);
        when(medicoCommandPort.create(any(Medico.class))).thenReturn(medico);

        Medico resultado = medicoDomainService.registrar(medico);

        assertEquals(medico, resultado);
        verify(medicoCommandPort, times(1)).create(medico);
    }

    @Test
    void registrar_emailDuplicado_deberiaLanzarExcepcion() {
        Medico medico = new Medico();
        medico.setNombreCompleto("Dr. Juan Perez");
        medico.setEspecialidad("Cardiologia");
        medico.setEmail("juan@test.com");

        when(medicoQueryPort.existsByEmail("juan@test.com")).thenReturn(true);

        assertThrows(IllegalArgumentException.class, () -> {
            medicoDomainService.registrar(medico);
        });

        verify(medicoCommandPort, never()).create(any());
    }

    @Test
    void registrar_emailNull_deberiaPermitir() {
        Medico medico = new Medico();
        medico.setNombreCompleto("Dr. Juan Perez");
        medico.setEspecialidad("Cardiologia");
        medico.setEmail(null);

        when(medicoCommandPort.create(any(Medico.class))).thenReturn(medico);

        Medico resultado = medicoDomainService.registrar(medico);

        assertEquals(medico, resultado);
        verify(medicoQueryPort, never()).existsByEmail(any());
    }

    @Test
    void registrar_emailBlank_deberiaPermitir() {
        Medico medico = new Medico();
        medico.setNombreCompleto("Dr. Juan Perez");
        medico.setEspecialidad("Cardiologia");
        medico.setEmail("   ");

        when(medicoCommandPort.create(any(Medico.class))).thenReturn(medico);

        Medico resultado = medicoDomainService.registrar(medico);

        assertEquals(medico, resultado);
    }

    @Test
    void actualizar_deberiaLlamarCommandPort() {
        Medico medico = new Medico();
        medico.setId(1L);
        medico.setNombreCompleto("Dr. Juan Perez");
        medico.setEspecialidad("Cardiologia");

        when(medicoQueryPort.findById(1L)).thenReturn(Optional.of(medico));
        when(medicoCommandPort.update(any(Medico.class))).thenReturn(medico);

        Medico resultado = medicoDomainService.actualizar(medico);

        assertEquals(medico, resultado);
        verify(medicoCommandPort, times(1)).update(medico);
    }

    @Test
    void actualizar_noExiste_deberiaLanzarExcepcion() {
        Medico medico = new Medico();
        medico.setId(999L);

        when(medicoQueryPort.findById(999L)).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> {
            medicoDomainService.actualizar(medico);
        });

        verify(medicoCommandPort, never()).update(any());
    }

    @Test
    void eliminar_deberiaLlamarCommandPort() {
        Long id = 1L;

        when(medicoQueryPort.findById(id)).thenReturn(Optional.of(new Medico()));

        medicoDomainService.eliminar(id);

        verify(medicoCommandPort, times(1)).deleteById(id);
    }

    @Test
    void eliminar_noExiste_deberiaLanzarExcepcion() {
        Long id = 999L;

        when(medicoQueryPort.findById(id)).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> {
            medicoDomainService.eliminar(id);
        });

        verify(medicoCommandPort, never()).deleteById(any());
    }

    @Test
    void obtenerPorId_deberiaRetornarMedico() {
        Long id = 1L;
        Medico medico = new Medico();
        medico.setId(id);

        when(medicoQueryPort.findById(id)).thenReturn(Optional.of(medico));

        Medico resultado = medicoDomainService.obtenerPorId(id);

        assertEquals(medico, resultado);
    }

    @Test
    void obtenerPorId_noExiste_deberiaLanzarExcepcion() {
        Long id = 999L;

        when(medicoQueryPort.findById(id)).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class, () -> {
            medicoDomainService.obtenerPorId(id);
        });
    }

    @Test
    void listarTodos_deberiaRetornarLista() {
        List<Medico> medicos = List.of(new Medico(), new Medico());

        when(medicoQueryPort.findAll()).thenReturn(medicos);

        List<Medico> resultado = medicoDomainService.listarTodos();

        assertEquals(2, resultado.size());
    }

    @Test
    void listarTodos_vacia_deberiaRetornarListaVacia() {
        when(medicoQueryPort.findAll()).thenReturn(List.of());

        List<Medico> resultado = medicoDomainService.listarTodos();

        assertTrue(resultado.isEmpty());
    }
}