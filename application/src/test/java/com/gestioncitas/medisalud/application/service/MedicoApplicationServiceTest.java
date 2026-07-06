package com.gestioncitas.medisalud.application.service;

import com.gestioncitas.medisalud.application.dto.command.MedicoCreateCommand;
import com.gestioncitas.medisalud.application.dto.command.MedicoUpdateCommand;
import com.gestioncitas.medisalud.domain.model.Medico;
import com.gestioncitas.medisalud.domain.service.MedicoDomainService;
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
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class MedicoApplicationServiceTest {

    @Mock
    private MedicoDomainService medicoDomainService;

    @InjectMocks
    private MedicoApplicationService medicoApplicationService;

    private MedicoCreateCommand createCommand;
    private MedicoUpdateCommand updateCommand;
    private Medico medicoExistente;

    @BeforeEach
    void setUp() {
        createCommand = new MedicoCreateCommand();
        createCommand.setNombreCompleto("Dr. Juan Carlos Perez Garcia");
        createCommand.setEspecialidad("Cardiologia");
        createCommand.setTelefono("999123456");
        createCommand.setEmail("juan.perez@medisalud.com");

        updateCommand = new MedicoUpdateCommand();
        updateCommand.setNombreCompleto("Dr. Juan Carlos Perez Rodriguez");
        updateCommand.setEspecialidad("Cardiologia Pediatrica");
        updateCommand.setTelefono("999654321");
        updateCommand.setEmail("juan.rodriguez@medisalud.com");

        medicoExistente = new Medico(1L, "Dr. Juan Carlos Perez Garcia", "Cardiologia", "999123456", "juan.perez@medisalud.com");
    }

    @Nested
    @DisplayName("Registrar Medico - Happy Path")
    class RegistrarHappyPath {

        @Test
        @DisplayName("Debe registrar un medico con datos validos y retornar el dominio")
        void registrar_debeRetornarMedicoCuandoDatosValidos() {
            when(medicoDomainService.registrar(any(Medico.class))).thenReturn(medicoExistente);

            Medico resultado = medicoApplicationService.registrar(createCommand);

            assertNotNull(resultado);
            assertEquals("Dr. Juan Carlos Perez Garcia", resultado.getNombreCompleto());
            assertEquals("Cardiologia", resultado.getEspecialidad());
            assertEquals("999123456", resultado.getTelefono());
            assertEquals("juan.perez@medisalud.com", resultado.getEmail());
            verify(medicoDomainService, times(1)).registrar(any(Medico.class));
        }

        @Test
        @DisplayName("Debe registrar un medico sin telefono ni email")
        void registrar_debeFuncionarSinTelefonoNiEmail() {
            MedicoCreateCommand commandSinContacto = new MedicoCreateCommand();
            commandSinContacto.setNombreCompleto("Dra. Maria Lopez");
            commandSinContacto.setEspecialidad("Dermatologia");

            Medico medicoEsperado = new Medico(2L, "Dra. Maria Lopez", "Dermatologia", null, null);
            when(medicoDomainService.registrar(any(Medico.class))).thenReturn(medicoEsperado);

            Medico resultado = medicoApplicationService.registrar(commandSinContacto);

            assertNotNull(resultado);
            assertEquals("Dra. Maria Lopez", resultado.getNombreCompleto());
            assertNull(resultado.getTelefono());
            assertNull(resultado.getEmail());
        }

        @Test
        @DisplayName("Debe asignar ID despues de registrar")
        void registrar_debeAsignarIdAlMedico() {
            Medico medicoConId = new Medico(42L, "Dr. Pedro Sanchez", "Neurologia", "987654321", "pedro@medisalud.com");
            when(medicoDomainService.registrar(any(Medico.class))).thenReturn(medicoConId);

            Medico resultado = medicoApplicationService.registrar(createCommand);

            assertEquals(42L, resultado.getId());
        }
    }

    @Nested
    @DisplayName("Registrar Medico - Validaciones")
    class RegistrarValidaciones {

        @Test
        @DisplayName("Debe lanzar excepcion cuando nombreCompleto es nulo")
        void registrar_debeLanzarExcepcionCuandoNombreNulo() {
            MedicoCreateCommand command = new MedicoCreateCommand();
            command.setEspecialidad("Cardiologia");
            command.setTelefono("999123456");

            assertThrows(IllegalArgumentException.class, () -> medicoApplicationService.registrar(command));
        }

        @Test
        @DisplayName("Debe lanzar excepcion cuando nombreCompleto esta en blanco")
        void registrar_debeLanzarExcepcionCuandoNombreEnBlanco() {
            MedicoCreateCommand command = new MedicoCreateCommand();
            command.setNombreCompleto("   ");
            command.setEspecialidad("Cardiologia");

            assertThrows(IllegalArgumentException.class, () -> medicoApplicationService.registrar(command));
        }

        @Test
        @DisplayName("Debe lanzar excepcion cuando nombreCompleto tiene menos de 3 caracteres")
        void registrar_debeLanzarExcepcionCuandoNombreMuyCorto() {
            MedicoCreateCommand command = new MedicoCreateCommand();
            command.setNombreCompleto("Dr");
            command.setEspecialidad("Cardiologia");

            assertThrows(IllegalArgumentException.class, () -> medicoApplicationService.registrar(command));
        }

        @Test
        @DisplayName("Debe lanzar excepcion cuando nombreCompleto tiene mas de 100 caracteres")
        void registrar_debeLanzarExcepcionCuandoNombreMuyLargo() {
            MedicoCreateCommand command = new MedicoCreateCommand();
            command.setNombreCompleto("Dr. " + "A".repeat(100));
            command.setEspecialidad("Cardiologia");

            assertThrows(IllegalArgumentException.class, () -> medicoApplicationService.registrar(command));
        }

        @Test
        @DisplayName("Debe lanzar excepcion cuando especialidad es nula")
        void registrar_debeLanzarExcepcionCuandoEspecialidadNula() {
            MedicoCreateCommand command = new MedicoCreateCommand();
            command.setNombreCompleto("Dr. Juan Perez");

            assertThrows(IllegalArgumentException.class, () -> medicoApplicationService.registrar(command));
        }

        @Test
        @DisplayName("Debe lanzar excepcion cuando especialidad esta en blanco")
        void registrar_debeLanzarExcepcionCuandoEspecialidadEnBlanco() {
            MedicoCreateCommand command = new MedicoCreateCommand();
            command.setNombreCompleto("Dr. Juan Perez");
            command.setEspecialidad("   ");

            assertThrows(IllegalArgumentException.class, () -> medicoApplicationService.registrar(command));
        }

        @Test
        @DisplayName("Debe lanzar excepcion cuando telefono tiene menos de 7 digitos")
        void registrar_debeLanzarExcepcionCuandoTelefonoInvalido() {
            MedicoCreateCommand command = new MedicoCreateCommand();
            command.setNombreCompleto("Dr. Juan Perez");
            command.setEspecialidad("Cardiologia");
            command.setTelefono("12345");

            assertThrows(IllegalArgumentException.class, () -> medicoApplicationService.registrar(command));
        }

        @Test
        @DisplayName("Debe lanzar excepcion cuando email tiene formato invalido")
        void registrar_debeLanzarExcepcionCuandoEmailInvalido() {
            MedicoCreateCommand command = new MedicoCreateCommand();
            command.setNombreCompleto("Dr. Juan Perez");
            command.setEspecialidad("Cardiologia");
            command.setTelefono("999123456");
            command.setEmail("email-invalido");

            assertThrows(IllegalArgumentException.class, () -> medicoApplicationService.registrar(command));
        }

        @Test
        @DisplayName("Debe aceptar telefono con exactamente 7 digitos")
        void registrar_debeAceptarTelefonoCon7Digitos() {
            MedicoCreateCommand command = new MedicoCreateCommand();
            command.setNombreCompleto("Dr. Juan Perez");
            command.setEspecialidad("Cardiologia");
            command.setTelefono("1234567");

            Medico medicoEsperado = new Medico(1L, "Dr. Juan Perez", "Cardiologia", "1234567", null);
            when(medicoDomainService.registrar(any(Medico.class))).thenReturn(medicoEsperado);

            assertDoesNotThrow(() -> medicoApplicationService.registrar(command));
        }

        @Test
        @DisplayName("Debe aceptar email con formato valido")
        void registrar_debeAceptarEmailValido() {
            MedicoCreateCommand command = new MedicoCreateCommand();
            command.setNombreCompleto("Dr. Juan Perez");
            command.setEspecialidad("Cardiologia");
            command.setTelefono("999123456");
            command.setEmail("juan.perez@medisalud.com");

            Medico medicoEsperado = new Medico(1L, "Dr. Juan Perez", "Cardiologia", "999123456", "juan.perez@medisalud.com");
            when(medicoDomainService.registrar(any(Medico.class))).thenReturn(medicoEsperado);

            assertDoesNotThrow(() -> medicoApplicationService.registrar(command));
        }
    }

    @Nested
    @DisplayName("Actualizar Medico - Happy Path")
    class ActualizarHappyPath {

        @Test
        @DisplayName("Debe actualizar un medico existente")
        void actualizar_debeActualizarMedicoExistente() {
            when(medicoDomainService.obtenerPorId(1L)).thenReturn(medicoExistente);
            when(medicoDomainService.actualizar(any(Medico.class))).thenReturn(medicoExistente);

            Medico resultado = medicoApplicationService.actualizar(1L, updateCommand);

            assertNotNull(resultado);
            assertEquals("Dr. Juan Carlos Perez Rodriguez", resultado.getNombreCompleto());
            assertEquals("Cardiologia Pediatrica", resultado.getEspecialidad());
            assertEquals("999654321", resultado.getTelefono());
            assertEquals("juan.rodriguez@medisalud.com", resultado.getEmail());
        }

        @Test
        @DisplayName("Debe actualizar solo nombre y especialidad")
        void actualizar_debeActualizarSoloCamposObligatorios() {
            MedicoUpdateCommand commandParcial = new MedicoUpdateCommand();
            commandParcial.setNombreCompleto("Dr. Nuevo Nombre");
            commandParcial.setEspecialidad("Nueva Especialidad");

            Medico medicoActualizado = new Medico(1L, "Dr. Nuevo Nombre", "Nueva Especialidad", "999123456", "juan.perez@medisalud.com");
            when(medicoDomainService.obtenerPorId(1L)).thenReturn(medicoExistente);
            when(medicoDomainService.actualizar(any(Medico.class))).thenReturn(medicoActualizado);

            Medico resultado = medicoApplicationService.actualizar(1L, commandParcial);

            assertEquals("Dr. Nuevo Nombre", resultado.getNombreCompleto());
            assertEquals("Nueva Especialidad", resultado.getEspecialidad());
            assertEquals("999123456", resultado.getTelefono());
        }
    }

    @Nested
    @DisplayName("Actualizar Medico - Validaciones y Errores")
    class ActualizarValidaciones {

        @Test
        @DisplayName("Debe lanzar excepcion cuando medico no existe")
        void actualizar_debeLanzarExcepcionCuandoMedicoNoExiste() {
            when(medicoDomainService.obtenerPorId(999L)).thenReturn(null);

            assertThrows(NullPointerException.class, () -> medicoApplicationService.actualizar(999L, updateCommand));
        }

        @Test
        @DisplayName("Debe lanzar excepcion cuando nombre es invalido en actualizacion")
        void actualizar_debeLanzarExcepcionCuandoNombreInvalido() {
            MedicoUpdateCommand commandInvalido = new MedicoUpdateCommand();
            commandInvalido.setNombreCompleto("Dr");
            commandInvalido.setEspecialidad("Cardiologia");

            when(medicoDomainService.obtenerPorId(1L)).thenReturn(medicoExistente);

            assertThrows(IllegalArgumentException.class, () -> medicoApplicationService.actualizar(1L, commandInvalido));
        }

        @Test
        @DisplayName("Debe lanzar excepcion cuando especialidad es invalida en actualizacion")
        void actualizar_debeLanzarExcepcionCuandoEspecialidadInvalida() {
            MedicoUpdateCommand commandInvalido = new MedicoUpdateCommand();
            commandInvalido.setNombreCompleto("Dr. Juan Perez");
            commandInvalido.setEspecialidad("   ");

            when(medicoDomainService.obtenerPorId(1L)).thenReturn(medicoExistente);

            assertThrows(IllegalArgumentException.class, () -> medicoApplicationService.actualizar(1L, commandInvalido));
        }
    }

    @Nested
    @DisplayName("Eliminar Medico")
    class Eliminar {

        @Test
        @DisplayName("Debe eliminar un medico existente")
        void eliminar_debeEliminarMedicoExistente() {
            doNothing().when(medicoDomainService).eliminar(1L);

            assertDoesNotThrow(() -> medicoApplicationService.eliminar(1L));

            verify(medicoDomainService, times(1)).eliminar(1L);
        }

        @Test
        @DisplayName("Debe eliminar con ID valido")
        void eliminar_debeFuncionarConIdValido() {
            doNothing().when(medicoDomainService).eliminar(42L);

            assertDoesNotThrow(() -> medicoApplicationService.eliminar(42L));

            verify(medicoDomainService, times(1)).eliminar(42L);
        }
    }

    @Nested
    @DisplayName("Obtener Medico por ID")
    class ObtenerPorId {

        @Test
        @DisplayName("Debe retornar medico cuando existe")
        void obtenerPorId_debeRetornarMedicoCuandoExiste() {
            when(medicoDomainService.obtenerPorId(1L)).thenReturn(medicoExistente);

            Medico resultado = medicoApplicationService.obtenerPorId(1L);

            assertNotNull(resultado);
            assertEquals(1L, resultado.getId());
            assertEquals("Dr. Juan Carlos Perez Garcia", resultado.getNombreCompleto());
            assertEquals("Cardiologia", resultado.getEspecialidad());
        }

        @Test
        @DisplayName("Debe retornar null cuando medico no existe")
        void obtenerPorId_debeRetornarNullCuandoNoExiste() {
            when(medicoDomainService.obtenerPorId(999L)).thenReturn(null);

            Medico resultado = medicoApplicationService.obtenerPorId(999L);

            assertNull(resultado);
        }

        @Test
        @DisplayName("Debe retornar medico con todos los campos")
        void obtenerPorId_debeRetornarTodosLosCampos() {
            Medico medicoCompleto = new Medico(1L, "Dr. Ana Maria Gomez Ruiz", "Neurologia", "999111222", "ana.gomez@medisalud.com");
            when(medicoDomainService.obtenerPorId(1L)).thenReturn(medicoCompleto);

            Medico resultado = medicoApplicationService.obtenerPorId(1L);

            assertEquals("Dr. Ana Maria Gomez Ruiz", resultado.getNombreCompleto());
            assertEquals("Neurologia", resultado.getEspecialidad());
            assertEquals("999111222", resultado.getTelefono());
            assertEquals("ana.gomez@medisalud.com", resultado.getEmail());
        }
    }

    @Nested
    @DisplayName("Listar Todos los Medicos")
    class ListarTodos {

        @Test
        @DisplayName("Debe retornar lista con todos los medicos")
        void listarTodos_debeRetornarListaConMedicos() {
            Medico medico1 = new Medico(1L, "Dr. Juan Perez", "Cardiologia", "999123456", "juan@medisalud.com");
            Medico medico2 = new Medico(2L, "Dra. Maria Lopez", "Dermatologia", "999654321", "maria@medisalud.com");
            Medico medico3 = new Medico(3L, "Dr. Pedro Sanchez", "Neurologia", "987654321", "pedro@medisalud.com");
            List<Medico> medicosEsperados = Arrays.asList(medico1, medico2, medico3);

            when(medicoDomainService.listarTodos()).thenReturn(medicosEsperados);

            List<Medico> resultado = medicoApplicationService.listarTodos();

            assertNotNull(resultado);
            assertEquals(3, resultado.size());
            assertEquals("Dr. Juan Perez", resultado.get(0).getNombreCompleto());
            assertEquals("Dra. Maria Lopez", resultado.get(1).getNombreCompleto());
            assertEquals("Dr. Pedro Sanchez", resultado.get(2).getNombreCompleto());
        }

        @Test
        @DisplayName("Debe retornar lista vacia cuando no hay medicos")
        void listarTodos_debeRetornarListaVacia() {
            when(medicoDomainService.listarTodos()).thenReturn(List.of());

            List<Medico> resultado = medicoApplicationService.listarTodos();

            assertNotNull(resultado);
            assertTrue(resultado.isEmpty());
            assertEquals(0, resultado.size());
        }

        @Test
        @DisplayName("Debe retornar un medico cuando solo hay uno")
        void listarTodos_debeRetornarUnMedico() {
            Medico unicoMedico = new Medico(1L, "Dr. Unico", "Especialidad Unica", "999000000", "unico@medisalud.com");
            when(medicoDomainService.listarTodos()).thenReturn(List.of(unicoMedico));

            List<Medico> resultado = medicoApplicationService.listarTodos();

            assertNotNull(resultado);
            assertEquals(1, resultado.size());
            assertEquals("Dr. Unico", resultado.get(0).getNombreCompleto());
        }
    }
}