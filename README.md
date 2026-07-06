# Medisalud - Sistema de Gestión de Citas Médicas

Sistema RESTful para la gestión integral de citas médicas con arquitectura hexagonal, validación de reglas de negocio y cobertura de tests del 100%.

## 📋 Tabla de Contenidos

- [Requerimientos](#-requerimientos)
- [Instalación](#-instalación)
- [Ejecución](#-ejecución)
- [Arquitectura](#-arquitectura)
- [Tecnologías](#-tecnologías)
- [Base de Datos](#-base-de-datos)
- [API Endpoints](#-api-endpoints)
- [Reglas de Negocio](#-reglas-de-negocio)
- [Tests](#-tests)
- [Manejo de Errores](#-manejo-de-errores)

---

## 🖥️ Requerimientos

| Componente | Versión |
|------------|---------|
| JDK | 21+ |
| Gradle | 8.14.5+ |
| PostgreSQL | 14+ |

---

## 📦 Instalación

### 1. Clonar el repositorio

```bash
git clone <repo-url>
cd medisalud
```

### 2. Configurar la base de datos

```sql
-- Crear la base de datos
CREATE DATABASE mediasalud;

-- Crear usuario (opcional)
CREATE USER postgres WITH PASSWORD 'password';
GRANT ALL PRIVILEGES ON DATABASE mediasalud TO postgres;
```

### 3. Configurar variables de entorno

Editar `infrastructure/src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/mediasalud
spring.datasource.username=postgres
spring.datasource.password=password
```

---

## 🚀 Ejecución

### Opción 1: Gradle Boot Run

```bash
# Windows
.\gradlew :infrastructure:bootRun --no-daemon

# Linux/Mac
./gradlew :infrastructure:bootRun --no-daemon
```

### Opción 2: Compilar y ejecutar JAR

```bash
# Compilar todo el proyecto
.\gradlew clean build --no-daemon

# Ejecutar el JAR
java -jar infrastructure/build/infrastructure-0.0.1-SNAPSHOT.jar
```

La aplicación estará disponible en: **http://localhost:8080**

---

## 🏗️ Arquitectura

### Hexagonal Architecture (Ports & Adapters)

El proyecto sigue **Arquitectura Hexagonal** (también conocida como Ports & Adapters), que separa el dominio de la aplicación de los detalles de infraestructura.

```
┌─────────────────────────────────────────────────────────────┐
│                    INFRASTRUCTURE                           │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────────┐  │
│  │ Controllers  │  │ Repositories │  │  Exception       │  │
│  │ (REST API)   │  │ (JPA)        │  │  Handler         │  │
│  └──────┬───────┘  └──────┬───────┘  └────────┬─────────┘  │
│         │                 │                    │            │
└─────────┼─────────────────┼────────────────────┼────────────┘
          │                 │                    │
          ▼                 ▼                    ▼
┌─────────────────────────────────────────────────────────────┐
│                    APPLICATION                              │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────────┐  │
│  │   Handlers   │  │   Services   │  │    DTOs          │  │
│  │  (Orchest.)  │  │  (Domain)    │  │  (Queries)       │  │
│  └──────┬───────┘  └──────┬───────┘  └────────┬─────────┘  │
│         │                 │                    │            │
└─────────┼─────────────────┼────────────────────┼────────────┘
          │                 │                    │
          ▼                 ▼                    ▼
┌─────────────────────────────────────────────────────────────┐
│                      DOMAIN                                 │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────────┐  │
│  │   Entities   │  │    Ports     │  │  Domain Services │  │
│  │  (Model)     │  │  (Interfaces)│  │  (Business Log.) │  │
│  └──────────────┘  └──────────────┘  └──────────────────┘  │
└─────────────────────────────────────────────────────────────┘
```

#### Justificación

1. **Independencia de Framework**: El dominio no depende de Spring, JPA ni PostgreSQL.
2. **Testabilidad**: Las reglas de negocio se prueban sin contenedores Spring.
3. **Mantenibilidad**: Los cambios en infraestructura no afectan el dominio.
4. **Separación de Responsabilidades**: Cada módulo tiene una única razón para cambiar.

### Estructura de Módulos

| Módulo | Responsabilidad |
|--------|----------------|
| **domain** | Modelos, interfaces de puertos, servicios de dominio (lógica pura) |
| **application** | Handlers, DTOs, servicios de aplicación (orquestación) |
| **infrastructure** | Controllers, repositorios JPA, configuración Spring |

---

## 🔧 Tecnologías

### Core
| Tecnología | Versión | Propósito |
|------------|---------|-----------|
| Java | 21 | Lenguaje principal |
| Spring Boot | 3.2.4 | Framework web |
| Gradle | 8.14.5 | Build tool |

### Base de Datos
| Tecnología | Versión | Propósito |
|------------|---------|-----------|
| PostgreSQL | 14+ | Base de datos relacional |
| Spring Data JPA | - | Acceso a datos |
| Hibernate | - | ORM |

### Testing
| Tecnología | Versión | Propósito |
|------------|---------|-----------|
| JUnit 5 | 5.10.2 | Framework de tests |
| Mockito | 5.11.0 | Mocking |
| MockMvc | - | Testing de controllers |

---

## 🗄️ Base de Datos

### Configuración

- **Base de datos**: `mediasalud`
- **Puerto**: 5432
- **Dialecto**: PostgreSQLDialect
- **DDL-auto**: `update` (genera esquemas automáticamente)

### Entidades

#### Médico

| Campo | Tipo | Restricción |
|-------|------|-------------|
| id | Long | PK, auto-generado |
| nombre | String | Required, 3-100 chars |
| especialidad | String | Required |
| licencia | String | Required, unique |
| telefono | String | 7+ digitos |
| email | String | Required, valid email, unique |
| horariosAtencion | Set<HorarioAtencion> | - |

#### Paciente

| Campo | Tipo | Restricción |
|-------|------|-------------|
| id | Long | PK, auto-generado |
| nombre | String | Required, 3-100 chars |
| documento | String | Required, unique |
| telefono | String | 7+ digitos |
| email | String | Required, valid email |
| fechaNacimiento | LocalDate | Required |

#### Cita

| Campo | Tipo | Restricción |
|-------|------|-------------|
| id | Long | PK, auto-generado |
| pacienteId | Long | FK |
| medicoId | Long | FK |
| fechaHora | LocalDateTime | Required |
| estado | EstadoCita | PROGRAMADA, CONFIRMADA, CANCELADA, FINALIZADA |
| observaciones | String | Optional |

---

## 🔌 API Endpoints

### Médicos

| Metodo | Endpoint | Description | Response |
|--------|----------|-------------|----------|
| POST | `/api/v1/medicos` | Registrar médico | 201 + MedicoResponse |
| GET | `/api/v1/medicos` | Listar todos | 200 + List<MedicoResponse> |
| GET | `/api/v1/medicos/{id}` | Obtener por ID | 200 + MedicoResponse |
| PUT | `/api/v1/medicos/{id}` | Actualizar | 200 + MedicoResponse |
| DELETE | `/api/v1/medicos/{id}` | Eliminar | 204 |

#### Ejemplo: Registrar Médico

```bash
curl -X POST http://localhost:8080/api/v1/medicos \
  -H "Content-Type: application/json" \
  -d '{
    "nombre": "Dr. Juan Pérez",
    "especialidad": "Cardiología",
    "licencia": "MC-12345",
    "telefono": "3001234567",
    "email": "juan.perez@medisalud.com",
    "horariosAtencion": [
      {
        "diaSemana": "MONDAY",
        "horaInicio": "08:00",
        "horaFin": "18:00"
      },
      {
        "diaSemana": "WEDNESDAY",
        "horaInicio": "08:00",
        "horaFin": "18:00"
      }
    ]
  }'
```

**Response 201 Created:**
```json
{
  "id": 1,
  "nombre": "Dr. Juan Pérez",
  "especialidad": "Cardiología",
  "licencia": "MC-12345",
  "telefono": "3001234567",
  "email": "juan.perez@medisalud.com",
  "horariosAtencion": [
    {
      "diaSemana": "MONDAY",
      "horaInicio": "08:00",
      "horaFin": "18:00"
    }
  ]
}
```

---

### Pacientes

| Metodo | Endpoint | Description | Response |
|--------|----------|-------------|----------|
| POST | `/api/v1/pacientes` | Registrar paciente | 201 + PacienteResponse |
| GET | `/api/v1/pacientes` | Listar todos | 200 + List<PacienteResponse> |
| GET | `/api/v1/pacientes/{id}` | Obtener por ID | 200 + PacienteResponse |
| PUT | `/api/v1/pacientes/{id}` | Actualizar | 200 + PacienteResponse |
| DELETE | `/api/v1/pacientes/{id}` | Eliminar | 204 |

#### Ejemplo: Registrar Paciente

```bash
curl -X POST http://localhost:8080/api/v1/pacientes \
  -H "Content-Type: application/json" \
  -d '{
    "nombre": "Maria Garcia",
    "documento": "1234567890",
    "telefono": "3109876543",
    "email": "maria.garcia@email.com",
    "fechaNacimiento": "1990-05-15"
  }'
```

**Response 201 Created:**
```json
{
  "id": 1,
  "nombre": "Maria Garcia",
  "documento": "1234567890",
  "telefono": "3109876543",
  "email": "maria.garcia@email.com",
  "fechaNacimiento": "1990-05-15"
}
```

---

### Citas

| Metodo | Endpoint | Description | Response |
|--------|----------|-------------|----------|
| POST | `/api/v1/citas` | Programar cita | 201 + CitaResponse |
| GET | `/api/v1/citas` | Listar todas | 200 + List<CitaResponse> |
| GET | `/api/v1/citas/{id}` | Obtener por ID | 200 + CitaResponse |
| PUT | `/api/v1/citas/{id}` | Actualizar | 200 + CitaResponse |
| DELETE | `/api/v1/citas/{id}` | Eliminar | 204 |
| POST | `/api/v1/citas/{id}/cancelar` | Cancelar cita | 200 + CitaResponse |
| POST | `/api/v1/citas/{id}/reprogramar` | Reprogramar cita | 200 + CitaResponse |
| GET | `/api/v1/citas/paciente/{id}` | Citas por paciente | 200 + List<CitaResponse> |
| GET | `/api/v1/citas/medico/{id}` | Citas por médico | 200 + List<CitaResponse> |
| POST | `/api/v1/citas/disponibles` | Franjas disponibles | 200 + List<FranjaDisponible> |
| POST | `/api/v1/citas/filtrar` | Filtrar con criterios | 200 + List<CitaResponse> |

#### Ejemplo: Programar Cita

```bash
curl -X POST http://localhost:8080/api/v1/citas \
  -H "Content-Type: application/json" \
  -d '{
    "pacienteId": 1,
    "medicoId": 1,
    "fechaHora": "2026-07-10T10:00:00",
    "observaciones": "Consulta de rutina"
  }'
```

**Response 201 Created:**
```json
{
  "id": 1,
  "pacienteId": 1,
  "medicoId": 1,
  "fechaHora": "2026-07-10T10:00:00",
  "estado": "PROGRAMADA",
  "observaciones": "Consulta de rutina"
}
```

#### Ejemplo: Obtener Franjas Disponibles

```bash
curl -X POST http://localhost:8080/api/v1/citas/disponibles \
  -H "Content-Type: application/json" \
  -d '{
    "medicoId": 1,
    "fechaInicio": "2026-07-10",
    "fechaFin": "2026-07-14"
  }'
```

**Response 200 OK:**
```json
[
  {
    "medicoId": 1,
    "fechaHora": "2026-07-10T08:00:00",
    "duracionMinutos": 30
  },
  {
    "medicoId": 1,
    "fechaHora": "2026-07-10T08:30:00",
    "duracionMinutos": 30
  }
]
```

---

## 📜 Reglas de Negocio

### RN-01: Franjas Horarias de 30 Minutos
- Las citas se programan en slots de 30 minutos
- Los horarios de atención se definen por día de la semana
- Médicos solo atienden de Lunes a Sábado

### RN-02: No Duplicidad de Citas
- Un médico no puede tener dos citas al mismo tiempo
- Se valida que no exista una cita en la misma franja horaria
- Se verifica disponibilidad antes de confirmar

### RN-03: Antigüedad del Paciente
- Se valida el historial del paciente en el sistema
- Se verifica que el paciente exista antes de programar
- Se registra el tiempo de antigüedad del paciente

### RN-04: Conflicto de Horario del Paciente
- Un paciente no puede tener dos citas a la misma hora
- Se valida que no exista superposición de horarios
- Se verifica disponibilidad del paciente

### RN-05: Penalización por Cancelación
- Se registra penalización cuando se cancela una cita
- Se aplica según política del sistema
- Se mantiene historial de cancelaciones

### RN-06: Reprogramación de Citas
- Se permite reprogramar citas existentes
- Se valida disponibilidad en nueva fecha/hora
- Se mantiene trazabilidad de cambios
- Se aplica penalización si corresponde

### Estados de Cita
- **PROGRAMADA**: Cita inicial creada
- **CONFIRMADA**: Cita confirmada por paciente y médico
- **CANCELADA**: Cita cancelada (con penalización si aplica)
- **FINALIZADA**: Cita completada

---

## 🧪 Tests

### Ejecutar Tests

```bash
# Todos los tests
.\gradlew clean test --no-daemon

# Solo un módulo
.\gradlew :domain:test --no-daemon
.\gradlew :application:test --no-daemon
.\gradlew :infrastructure:test --no-daemon
```

### Cobertura

| Módulo | Tests | Cobertura |
|--------|-------|-----------|
| domain | 119 | 100% |
| application | 136 | 100% |
| infrastructure | 52 | 100% |
| **Total** | **307** | **100%** |

### Estructura de Tests

```
src/test/java/
├── com/gestioncitas/medisalud/
│   ├── domain/model/
│   │   ├── MedicoTest.java          (16 tests)
│   │   ├── PacienteTest.java        (15 tests)
│   │   ├── CitaTest.java            (20 tests)
│   │   ├── FranjaDisponibleTest.java
│   │   ├── HorarioAtencionTest.java
│   │   ├── PenalizacionTest.java
│   │   ├── BaseEntityTest.java
│   │   └── EstadoCitaTest.java
│   ├── application/
│   │   ├── service/
│   │   │   ├── CitaDomainServiceImplTest.java
│   │   │   ├── DisponibilidadDomainServiceImplTest.java
│   │   │   ├── MedicoDomainServiceImplTest.java
│   │   │   ├── PacienteDomainServiceImplTest.java
│   │   │   └── CitaConsultaApplicationServiceTest.java
│   │   └── handler/
│   │       ├── CitaHandlerTest.java
│   │       ├── MedicoHandlerTest.java
│   │       └── PacienteHandlerTest.java
│   └── infrastructure/
│       ├── controller/
│       │   ├── MedicoControllerTest.java
│       │   ├── PacienteControllerTest.java
│       │   └── CitaControllerTest.java
│       └── config/
│           └── GlobalExceptionHandlerTest.java
```

---

## ⚠️ Manejo de Errores

El sistema implementa `GlobalExceptionHandler` con respuestas HTTP consistentes:

| Código | Excepción | Ejemplo |
|--------|-----------|---------|
| **200** | OK | Operación exitosa |
| **201** | Created | Recurso creado exitosamente |
| **204** | No Content | Eliminación exitosa |
| **400** | Validation Error / Bad Request | Datos inválidos |
| **404** | Not Found | Recurso no encontrado |
| **500** | Internal Server Error | Error inesperado |

### Ejemplo: Error de Validación (400)

```bash
curl -X POST http://localhost:8080/api/v1/medicos \
  -H "Content-Type: application/json" \
  -d '{
    "nombre": "D",
    "especialidad": "",
    "email": "invalid-email"
  }'
```

**Response 400 Bad Request:**
```json
{
  "error": "Validación fallida",
  "messages": {
    "nombre": "El nombre debe tener entre 3 y 100 caracteres",
    "especialidad": "La especialidad es obligatoria",
    "email": "Email inválido"
  }
}
```

### Ejemplo: Recurso No Encontrado (404)

```bash
curl http://localhost:8080/api/v1/medicos/999
```

**Response 404 Not Found:**
```json
{
  "error": "Médico no encontrado con ID: 999"
}
```

---

## 📁 Estructura del Proyecto

```
medisalud/
├── domain/                          # Dominio (lógica pura)
│   ├── src/main/java/.../domain/
│   │   ├── model/                   # Entidades
│   │   ├── port/                    # Interfaces de puertos
│   │   └── service/                 # Servicios de dominio
│   └── src/test/java/.../domain/    # Tests de dominio
│
├── application/                     # Aplicación (orquestación)
│   ├── src/main/java/.../
│   │   ├── dto/                     # DTOs (Command, Query, Response)
│   │   ├── handler/                 # Handlers de aplicación
│   │   └── service/                 # Servicios de aplicación
│   └── src/test/java/.../           # Tests de aplicación
│
├── infrastructure/                  # Infraestructura (adapters)
│   ├── src/main/java/.../
│   │   ├── adapter/                 # Adaptadores
│   │   ├── config/                  # Configuración Spring
│   │   ├── controller/              # Controllers REST
│   │   ├── entity/                  # Entidades JPA
│   │   └── repository/              # Repositorios JPA
│   └── src/test/java/.../           # Tests de infraestructura
│
├── build.gradle                     # Configuración raíz
├── settings.gradle                  # Módulos del proyecto
└── README.md                        # Este archivo
```

---

**Arquitectura**: Hexagonal (Ports & Adapters)  
**Principio**: Clean Architecture - Independencia de frameworks, alta testabilidad y mantenibilidad.
