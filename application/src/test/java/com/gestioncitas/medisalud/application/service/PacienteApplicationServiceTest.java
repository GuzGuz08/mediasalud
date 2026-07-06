package com.gestioncitas.medisalud.application.service;

import com.gestioncitas.medisalud.application.dto.command.PacienteCreateCommand;
import com.gestioncitas.medisalud.application.dto.command.PacienteUpdateCommand;
import com.gestioncitas.medisalud.domain.model.Paciente;
import com.gestioncitas.medisalud.domain.service.PacienteDomainService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PacienteApplicationServiceTest {

    @Mock
    private PacienteDomainService pacienteDomainService;

    @InjectMocks
    private PacienteApplicationService pacienteApplicationService;

    private PacienteCreateCommand createCommand;
    private PacienteUpdateCommand updateCommand;
    private Paciente pacienteExistente;

    @BeforeEach
    void setUp() {
        createCommand = new PacienteCreateCommand();
        createCommand.setNombreCompleto("Maria Elena Rodriguez Garcia");
        createCommand.setDocumentoIdentidad("71234567");
        createCommand.setTelefono("999123456");
        createCommand.setEmail("maria.rodriguez@medisalud.com");
        createCommand.setFechaNacimiento("1990-05-15");

        updateCommand = new PacienteUpdateCommand();
        updateCommand.setNombreCompleto("Maria Elena Rodriguez Lopez");
        updateCommand.setTelefono("999654321");
        updateCommand.setEmail("maria.lopez@medisalud.com");
        updateCommand.setFechaNacimiento("1990-05-15");

        pacienteExistente = new Paciente(1L, "Maria Elena Rodriguez Garcia", "71234567", "999123456", "maria.rodriguez@medisalud.com", "1990-05-15");
    }

    @Nested
    @DisplayName("Registrar Paciente - Happy Path")
    class RegistrarHappyPath {

        @Test
        @DisplayName("Debe registrar un paciente con datos validos y retornar el dominio")
        void registrar_debeRetornarPacienteCuandoDatosValidos() {
            when(pacienteDomainService.registrar(any(Paciente.class))).thenReturn(pacienteExistente);

            Paciente resultado = pacienteApplicationService.registrar(createCommand);

            assertNotNull(resultado);
            assertEquals("Maria Elena Rodriguez Garcia", resultado.getNombreCompleto());
            assertEquals("71234567", resultado.getDocumentoIdentidad());
            assertEquals("999123456", resultado.getTelefono());
            assertEquals("maria.rodriguez@medisalud.com", resultado.getEmail());
            assertEquals("1990-05-15", resultado.getFechaNacimiento());
            verify(pacienteDomainService, times(1)).registrar(any(Paciente.class));
        }

        @Test
        @DisplayName("Debe registrar un paciente sin fecha de nacimiento")
        void registrar_debeFuncionarSinFechaNacimiento() {
            PacienteCreateCommand commandSinFecha = new PacienteCreateCommand();
            commandSinFecha.setNombreCompleto("Carlos Alberto Torres Vega");
            commandSinFecha.setDocumentoIdentidad("72345678");
            commandSinFecha.setTelefono("999111222");
            commandSinFecha.setEmail("carlos.torres@medisalud.com");

            Paciente pacienteEsperado = new Paciente(2L, "Carlos Alberto Torres Vega", "72345678", "999111222", "carlos.torres@medisalud.com", null);
            when(pacienteDomainService.registrar(any(Paciente.class))).thenReturn(pacienteEsperado);

            Paciente resultado = pacienteApplicationService.registrar(commandSinFecha);

            assertNotNull(resultado);
            assertEquals("Carlos Alberto Torres Vega", resultado.getNombreCompleto());
            assertEquals("72345678", resultado.getDocumentoIdentidad());
            assertNull(resultado.getFechaNacimiento());
        }

        @Test
        @DisplayName("Debe asignar ID despues de registrar")
        void registrar_debeAsignarIdAlPaciente() {
            Paciente pacienteConId = new Paciente(42L, "Maria Elena Rodriguez Garcia", "71234567", "999123456", "maria.rodriguez@medisalud.com", "1990-05-15");
            when(pacienteDomainService.registrar(any(Paciente.class))).thenReturn(pacienteConId);

            Paciente resultado = pacienteApplicationService.registrar(createCommand);

            assertEquals(42L, resultado.getId());
        }
    }

    @Nested
    @DisplayName("Registrar Paciente - Validaciones")
    class RegistrarValidaciones {

        @Test
        @DisplayName("Debe lanzar excepcion cuando nombreCompleto es nulo")
        void registrar_debeLanzarExcepcionCuandoNombreNulo() {
            PacienteCreateCommand command = new PacienteCreateCommand();
            command.setDocumentoIdentidad("71234567");
            command.setTelefono("999123456");
            command.setEmail("maria@medisalud.com");

            assertThrows(IllegalArgumentException.class, () -> pacienteApplicationService.registrar(command));
        }

        @Test
        @DisplayName("Debe lanzar excepcion cuando nombreCompleto esta en blanco")
        void registrar_debeLanzarExcepcionCuandoNombreEnBlanco() {
            PacienteCreateCommand command = new PacienteCreateCommand();
            command.setNombreCompleto("   ");
            command.setDocumentoIdentidad("71234567");
            command.setTelefono("999123456");
            command.setEmail("maria@medisalud.com");

            assertThrows(IllegalArgumentException.class, () -> pacienteApplicationService.registrar(command));
        }

        @Test
        @DisplayName("Debe lanzar excepcion cuando nombreCompleto tiene menos de 3 caracteres")
        void registrar_debeLanzarExcepcionCuandoNombreMuyCorto() {
            PacienteCreateCommand command = new PacienteCreateCommand();
            command.setNombreCompleto("Ma");
            command.setDocumentoIdentidad("71234567");
            command.setTelefono("999123456");
            command.setEmail("maria@medisalud.com");

            assertThrows(IllegalArgumentException.class, () -> pacienteApplicationService.registrar(command));
        }

        @Test
        @DisplayName("Debe lanzar excepcion cuando nombreCompleto tiene mas de 100 caracteres")
        void registrar_debeLanzarExcepcionCuandoNombreMuyLargo() {
            PacienteCreateCommand command = new PacienteCreateCommand();
            command.setNombreCompleto("Ma " + "A".repeat(100));
            command.setDocumentoIdentidad("71234567");
            command.setTelefono("999123456");
            command.setEmail("maria@medisalud.com");

            assertThrows(IllegalArgumentException.class, () -> pacienteApplicationService.registrar(command));
        }

        @Test
        @DisplayName("Debe lanzar excepcion cuando documentoIdentidad es nulo")
        void registrar_debeLanzarExcepcionCuandoDocumentoNulo() {
            PacienteCreateCommand command = new PacienteCreateCommand();
            command.setNombreCompleto("Maria Elena Rodriguez");
            command.setTelefono("999123456");
            command.setEmail("maria@medisalud.com");

            assertThrows(IllegalArgumentException.class, () -> pacienteApplicationService.registrar(command));
        }

        @Test
        @DisplayName("Debe lanzar excepcion cuando documentoIdentidad esta en blanco")
        void registrar_debeLanzarExcepcionCuandoDocumentoEnBlanco() {
            PacienteCreateCommand command = new PacienteCreateCommand();
            command.setNombreCompleto("Maria Elena Rodriguez");
            command.setDocumentoIdentidad("   ");
            command.setTelefono("999123456");
            command.setEmail("maria@medisalud.com");

            assertThrows(IllegalArgumentException.class, () -> pacienteApplicationService.registrar(command));
        }

        @Test
        @DisplayName("Debe lanzar excepcion cuando documentoIdentidad tiene menos de 7 caracteres")
        void registrar_debeLanzarExcepcionCuandoDocumentoMuyCorto() {
            PacienteCreateCommand command = new PacienteCreateCommand();
            command.setNombreCompleto("Maria Elena Rodriguez");
            command.setDocumentoIdentidad("123456");
            command.setTelefono("999123456");
            command.setEmail("maria@medisalud.com");

            assertThrows(IllegalArgumentException.class, () -> pacienteApplicationService.registrar(command));
        }

        @Test
        @DisplayName("Debe lanzar excepcion cuando telefono es nulo")
        void registrar_debeLanzarExcepcionCuandoTelefonoNulo() {
            PacienteCreateCommand command = new PacienteCreateCommand();
            command.setNombreCompleto("Maria Elena Rodriguez");
            command.setDocumentoIdentidad("71234567");
            command.setEmail("maria@medisalud.com");

            assertThrows(IllegalArgumentException.class, () -> pacienteApplicationService.registrar(command));
        }

        @Test
        @DisplayName("Debe lanzar excepcion cuando telefono esta en blanco")
        void registrar_debeLanzarExcepcionCuandoTelefonoEnBlanco() {
            PacienteCreateCommand command = new PacienteCreateCommand();
            command.setNombreCompleto("Maria Elena Rodriguez");
            command.setDocumentoIdentidad("71234567");
            command.setTelefono("   ");
            command.setEmail("maria@medisalud.com");

            assertThrows(IllegalArgumentException.class, () -> pacienteApplicationService.registrar(command));
        }

        @Test
        @DisplayName("Debe lanzar excepcion cuando telefono tiene menos de 7 digitos")
        void registrar_debeLanzarExcepcionCuandoTelefonoInvalido() {
            PacienteCreateCommand command = new PacienteCreateCommand();
            command.setNombreCompleto("Maria Elena Rodriguez");
            command.setDocumentoIdentidad("71234567");
            command.setTelefono("12345");
            command.setEmail("maria@medisalud.com");

            assertThrows(IllegalArgumentException.class, () -> pacienteApplicationService.registrar(command));
        }

        @Test
        @DisplayName("Debe lanzar excepcion cuando email es nulo")
        void registrar_debeLanzarExcepcionCuandoEmailNulo() {
            PacienteCreateCommand command = new PacienteCreateCommand();
            command.setNombreCompleto("Maria Elena Rodriguez");
            command.setDocumentoIdentidad("71234567");
            command.setTelefono("999123456");

            assertThrows(IllegalArgumentException.class, () -> pacienteApplicationService.registrar(command));
        }

        @Test
        @DisplayName("Debe lanzar excepcion cuando email esta en blanco")
        void registrar_debeLanzarExcepcionCuandoEmailEnBlanco() {
            PacienteCreateCommand command = new PacienteCreateCommand();
            command.setNombreCompleto("Maria Elena Rodriguez");
            command.setDocumentoIdentidad("71234567");
            command.setTelefono("999123456");
            command.setEmail("   ");

            assertThrows(IllegalArgumentException.class, () -> pacienteApplicationService.registrar(command));
        }

        @Test
        @DisplayName("Debe lanzar excepcion cuando email tiene formato invalido")
        void registrar_debeLanzarExcepcionCuandoEmailInvalido() {
            PacienteCreateCommand command = new PacienteCreateCommand();
            command.setNombreCompleto("Maria Elena Rodriguez");
            command.setDocumentoIdentidad("71234567");
            command.setTelefono("999123456");
            command.setEmail("email-invalido");

            assertThrows(IllegalArgumentException.class, () -> pacienteApplicationService.registrar(command));
        }

        @Test
        @DisplayName("Debe aceptar telefono con exactamente 7 digitos")
        void registrar_debeAceptarTelefonoCon7Digitos() {
            PacienteCreateCommand command = new PacienteCreateCommand();
            command.setNombreCompleto("Maria Elena Rodriguez");
            command.setDocumentoIdentidad("71234567");
            command.setTelefono("1234567");
            command.setEmail("maria@medisalud.com");

            Paciente pacienteEsperado = new Paciente(1L, "Maria Elena Rodriguez", "71234567", "1234567", "maria@medisalud.com", null);
            when(pacienteDomainService.registrar(any(Paciente.class))).thenReturn(pacienteEsperado);

            assertDoesNotThrow(() -> pacienteApplicationService.registrar(command));
        }

        @Test
        @DisplayName("Debe aceptar email con formato valido")
        void registrar_debeAceptarEmailValido() {
            PacienteCreateCommand command = new PacienteCreateCommand();
            command.setNombreCompleto("Maria Elena Rodriguez");
            command.setDocumentoIdentidad("71234567");
            command.setTelefono("999123456");
            command.setEmail("maria.rodriguez@medisalud.com");

            Paciente pacienteEsperado = new Paciente(1L, "Maria Elena Rodriguez", "71234567", "999123456", "maria.rodriguez@medisalud.com", null);
            when(pacienteDomainService.registrar(any(Paciente.class))).thenReturn(pacienteEsperado);

            assertDoesNotThrow(() -> pacienteApplicationService.registrar(command));
        }
    }

    @Nested
    @DisplayName("Actualizar Paciente - Happy Path")
    class ActualizarHappyPath {

        @Test
        @DisplayName("Debe actualizar un paciente existente")
        void actualizar_debeActualizarPacienteExistente() {
            when(pacienteDomainService.obtenerPorId(1L)).thenReturn(pacienteExistente);
            when(pacienteDomainService.actualizar(any(Paciente.class))).thenReturn(pacienteExistente);

            Paciente resultado = pacienteApplicationService.actualizar(1L, updateCommand);

            assertNotNull(resultado);
            assertEquals("Maria Elena Rodriguez Lopez", resultado.getNombreCompleto());
            assertEquals("999654321", resultado.getTelefono());
            assertEquals("maria.lopez@medisalud.com", resultado.getEmail());
            assertEquals("1990-05-15", resultado.getFechaNacimiento());
        }

        @Test
        @DisplayName("Debe actualizar nombre, telefono y email manteniendo documento")
        void actualizar_debeActualizarCamposPermaneciendoDocumento() {
            when(pacienteDomainService.obtenerPorId(1L)).thenReturn(pacienteExistente);

            Paciente pacienteActualizado = new Paciente(1L, "Maria Elena Rodriguez Lopez", "71234567", "999654321", "maria.lopez@medisalud.com", "1990-05-15");
            when(pacienteDomainService.actualizar(any(Paciente.class))).thenReturn(pacienteActualizado);

            Paciente resultado = pacienteApplicationService.actualizar(1L, updateCommand);

            assertEquals("Maria Elena Rodriguez Lopez", resultado.getNombreCompleto());
            assertEquals("71234567", resultado.getDocumentoIdentidad());
            assertEquals("999654321", resultado.getTelefono());
            assertEquals("maria.lopez@medisalud.com", resultado.getEmail());
        }
    }

    @Nested
    @DisplayName("Actualizar Paciente - Validaciones y Errores")
    class ActualizarValidaciones {

        @Test
        @DisplayName("Debe lanzar excepcion cuando paciente no existe")
        void actualizar_debeLanzarExcepcionCuandoPacienteNoExiste() {
            when(pacienteDomainService.obtenerPorId(999L)).thenReturn(null);

            assertThrows(NullPointerException.class, () -> pacienteApplicationService.actualizar(999L, updateCommand));
        }

        @Test
        @DisplayName("Debe lanzar excepcion cuando nombre es invalido en actualizacion")
        void actualizar_debeLanzarExcepcionCuandoNombreInvalido() {
            PacienteUpdateCommand commandInvalido = new PacienteUpdateCommand();
            commandInvalido.setNombreCompleto("Ma");
            commandInvalido.setTelefono("999123456");
            commandInvalido.setEmail("maria@medisalud.com");

            when(pacienteDomainService.obtenerPorId(1L)).thenReturn(pacienteExistente);

            assertThrows(IllegalArgumentException.class, () -> pacienteApplicationService.actualizar(1L, commandInvalido));
        }

        @Test
        @DisplayName("Debe lanzar excepcion cuando telefono es invalido en actualizacion")
        void actualizar_debeLanzarExcepcionCuandoTelefonoInvalido() {
            PacienteUpdateCommand commandInvalido = new PacienteUpdateCommand();
            commandInvalido.setNombreCompleto("Maria Elena Rodriguez");
            commandInvalido.setTelefono("12345");
            commandInvalido.setEmail("maria@medisalud.com");

            when(pacienteDomainService.obtenerPorId(1L)).thenReturn(pacienteExistente);

            assertThrows(IllegalArgumentException.class, () -> pacienteApplicationService.actualizar(1L, commandInvalido));
        }

        @Test
        @DisplayName("Debe lanzar excepcion cuando email es invalido en actualizacion")
        void actualizar_debeLanzarExcepcionCuandoEmailInvalido() {
            PacienteUpdateCommand commandInvalido = new PacienteUpdateCommand();
            commandInvalido.setNombreCompleto("Maria Elena Rodriguez");
            commandInvalido.setTelefono("999123456");
            commandInvalido.setEmail("email-invalido");

            when(pacienteDomainService.obtenerPorId(1L)).thenReturn(pacienteExistente);

            assertThrows(IllegalArgumentException.class, () -> pacienteApplicationService.actualizar(1L, commandInvalido));
        }

        @Test
        @DisplayName("Debe lanzar excepcion cuando nombre esta en blanco en actualizacion")
        void actualizar_debeLanzarExcepcionCuandoNombreEnBlanco() {
            PacienteUpdateCommand commandInvalido = new PacienteUpdateCommand();
            commandInvalido.setNombreCompleto("   ");
            commandInvalido.setTelefono("999123456");
            commandInvalido.setEmail("maria@medisalud.com");

            when(pacienteDomainService.obtenerPorId(1L)).thenReturn(pacienteExistente);

            assertThrows(IllegalArgumentException.class, () -> pacienteApplicationService.actualizar(1L, commandInvalido));
        }
    }

    @Nested
    @DisplayName("Eliminar Paciente")
    class Eliminar {

        @Test
        @DisplayName("Debe eliminar un paciente existente")
        void eliminar_debeEliminarPacienteExistente() {
            doNothing().when(pacienteDomainService).eliminar(1L);

            assertDoesNotThrow(() -> pacienteApplicationService.eliminar(1L));

            verify(pacienteDomainService, times(1)).eliminar(1L);
        }

        @Test
        @DisplayName("Debe eliminar con ID valido")
        void eliminar_debeFuncionarConIdValido() {
            doNothing().when(pacienteDomainService).eliminar(42L);

            assertDoesNotThrow(() -> pacienteApplicationService.eliminar(42L));

            verify(pacienteDomainService, times(1)).eliminar(42L);
        }
    }

    @Nested
    @DisplayName("Obtener Paciente por ID")
    class ObtenerPorId {

        @Test
        @DisplayName("Debe retornar paciente cuando existe")
        void obtenerPorId_debeRetornarPacienteCuandoExiste() {
            when(pacienteDomainService.obtenerPorId(1L)).thenReturn(pacienteExistente);

            Paciente resultado = pacienteApplicationService.obtenerPorId(1L);

            assertNotNull(resultado);
            assertEquals(1L, resultado.getId());
            assertEquals("Maria Elena Rodriguez Garcia", resultado.getNombreCompleto());
            assertEquals("71234567", resultado.getDocumentoIdentidad());
            assertEquals("999123456", resultado.getTelefono());
            assertEquals("maria.rodriguez@medisalud.com", resultado.getEmail());
            assertEquals("1990-05-15", resultado.getFechaNacimiento());
        }

        @Test
        @DisplayName("Debe retornar null cuando paciente no existe")
        void obtenerPorId_debeRetornarNullCuandoNoExiste() {
            when(pacienteDomainService.obtenerPorId(999L)).thenReturn(null);

            Paciente resultado = pacienteApplicationService.obtenerPorId(999L);

            assertNull(resultado);
        }

        @Test
        @DisplayName("Debe retornar paciente con todos los campos")
        void obtenerPorId_debeRetornarTodosLosCampos() {
            Paciente pacienteCompleto = new Paciente(1L, "Carlos Alberto Torres Vega", "72345678", "999111222", "carlos.torres@medisalud.com", "1985-12-20");
            when(pacienteDomainService.obtenerPorId(1L)).thenReturn(pacienteCompleto);

            Paciente resultado = pacienteApplicationService.obtenerPorId(1L);

            assertEquals("Carlos Alberto Torres Vega", resultado.getNombreCompleto());
            assertEquals("72345678", resultado.getDocumentoIdentidad());
            assertEquals("999111222", resultado.getTelefono());
            assertEquals("carlos.torres@medisalud.com", resultado.getEmail());
            assertEquals("1985-12-20", resultado.getFechaNacimiento());
        }

        @Test
        @DisplayName("Debe retornar paciente sin fecha de nacimiento")
        void obtenerPorId_debeRetornarPacienteSinFechaNacimiento() {
            Paciente pacienteSinFecha = new Paciente(1L, "Ana Lucia Fernandez", "73456789", "999222333", "ana.fernandez@medisalud.com", null);
            when(pacienteDomainService.obtenerPorId(1L)).thenReturn(pacienteSinFecha);

            Paciente resultado = pacienteApplicationService.obtenerPorId(1L);

            assertNotNull(resultado);
            assertEquals("Ana Lucia Fernandez", resultado.getNombreCompleto());
            assertNull(resultado.getFechaNacimiento());
        }
    }

    @Nested
    @DisplayName("Listar Todos los Pacientes")
    class ListarTodos {

        @Test
        @DisplayName("Debe retornar lista con todos los pacientes")
        void listarTodos_debeRetornarListaConPacientes() {
            Paciente paciente1 = new Paciente(1L, "Maria Elena Rodriguez", "71234567", "999123456", "maria@medisalud.com", "1990-05-15");
            Paciente paciente2 = new Paciente(2L, "Carlos Alberto Torres", "72345678", "999654321", "carlos@medisalud.com", "1985-12-20");
            Paciente paciente3 = new Paciente(3L, "Ana Lucia Fernandez", "73456789", "987654321", "ana@medisalud.com", "1995-03-10");
            List<Paciente> pacientesEsperados = Arrays.asList(paciente1, paciente2, paciente3);

            when(pacienteDomainService.listarTodos()).thenReturn(pacientesEsperados);

            List<Paciente> resultado = pacienteApplicationService.listarTodos();

            assertNotNull(resultado);
            assertEquals(3, resultado.size());
            assertEquals("Maria Elena Rodriguez", resultado.get(0).getNombreCompleto());
            assertEquals("Carlos Alberto Torres", resultado.get(1).getNombreCompleto());
            assertEquals("Ana Lucia Fernandez", resultado.get(2).getNombreCompleto());
        }

        @Test
        @DisplayName("Debe retornar lista vacia cuando no hay pacientes")
        void listarTodos_debeRetornarListaVacia() {
            when(pacienteDomainService.listarTodos()).thenReturn(List.of());

            List<Paciente> resultado = pacienteApplicationService.listarTodos();

            assertNotNull(resultado);
            assertTrue(resultado.isEmpty());
            assertEquals(0, resultado.size());
        }

        @Test
        @DisplayName("Debe retornar un paciente cuando solo hay uno")
        void listarTodos_debeRetornarUnPaciente() {
            Paciente unicoPaciente = new Paciente(1L, "Unico Paciente", "71234567", "999000000", "unico@medisalud.com", "2000-01-01");
            when(pacienteDomainService.listarTodos()).thenReturn(List.of(unicoPaciente));

            List<Paciente> resultado = pacienteApplicationService.listarTodos();

            assertNotNull(resultado);
            assertEquals(1, resultado.size());
            assertEquals("Unico Paciente", resultado.get(0).getNombreCompleto());
        }

        @Test
        @DisplayName("Debe retornar lista con pacientes que tienen y no tienen fecha de nacimiento")
        void listarTodos_debeRetornarListaMixta() {
            Paciente conFecha = new Paciente(1L, "Maria Rodriguez", "71234567", "999123456", "maria@medisalud.com", "1990-05-15");
            Paciente sinFecha = new Paciente(2L, "Carlos Torres", "72345678", "999654321", "carlos@medisalud.com", null);
            List<Paciente> pacientesMixtos = Arrays.asList(conFecha, sinFecha);

            when(pacienteDomainService.listarTodos()).thenReturn(pacientesMixtos);

            List<Paciente> resultado = pacienteApplicationService.listarTodos();

            assertNotNull(resultado);
            assertEquals(2, resultado.size());
            assertEquals("1990-05-15", resultado.get(0).getFechaNacimiento());
            assertNull(resultado.get(1).getFechaNacimiento());
        }
    }
}