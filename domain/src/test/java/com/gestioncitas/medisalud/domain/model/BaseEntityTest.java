package com.gestioncitas.medisalud.domain.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


abstract class AbstractBaseEntityTest extends BaseEntity {
    
    protected AbstractBaseEntityTest() {
        super();
    }
    
    protected AbstractBaseEntityTest(Long id) {
        super(id);
    }
}


class BaseEntityTest {

    @Test
    void crearBaseEntity_sinParametros_deberiaTenerIdNull() {
        TestEntity entity = new TestEntity();

        assertNull(entity.getId());
    }

    @Test
    void crearBaseEntity_conId_deberiaEstablecerId() {
        TestEntity entity = new TestEntity(1L);

        assertEquals(1L, entity.getId());
    }

    @Test
    void setId_deberiaActualizarId() {
        TestEntity entity = new TestEntity();
        entity.setId(5L);

        assertEquals(5L, entity.getId());
    }

    @Test
    void equals_mismoId_deberiaRetornarTrue() {
        TestEntity entity1 = new TestEntity(1L);
        TestEntity entity2 = new TestEntity(1L);

        assertEquals(entity1, entity2);
    }

    @Test
    void equals_diferenteId_deberiaRetornarFalse() {
        TestEntity entity1 = new TestEntity(1L);
        TestEntity entity2 = new TestEntity(2L);

        assertNotEquals(entity1, entity2);
    }

    @Test
    void equals_null_deberiaRetornarFalse() {
        TestEntity entity = new TestEntity(1L);

        assertFalse(entity.equals(null));
    }

    @Test
    void equals_mismoObjeto_deberiaRetornarTrue() {
        TestEntity entity = new TestEntity(1L);

        assertTrue(entity.equals(entity));
    }

    @Test
    void equals_diferenteClase_deberiaRetornarFalse() {
        TestEntity entity = new TestEntity(1L);
        Object other = "string";

        assertFalse(entity.equals(other));
    }

    @Test
    void hashCode_mismoId_deberiaTenerMismoHashCode() {
        TestEntity entity1 = new TestEntity(1L);
        TestEntity entity2 = new TestEntity(1L);

        assertEquals(entity1, entity2);
    }

    @Test
    void toString_deberiaRetornarFormatoEsperado() {
        TestEntity entity = new TestEntity(1L);

        String toString = entity.toString();
        assertTrue(toString.contains("TestEntity"));
        assertTrue(toString.contains("id=1"));
    }

    @Test
    void toString_conIdNull_deberiaRetornarIdNull() {
        TestEntity entity = new TestEntity();

        String toString = entity.toString();
        assertTrue(toString.contains("TestEntity"));
        assertTrue(toString.contains("id=null"));
    }

    static class TestEntity extends BaseEntity {
        public TestEntity() {
            super();
        }

        public TestEntity(Long id) {
            super(id);
        }
    }
}