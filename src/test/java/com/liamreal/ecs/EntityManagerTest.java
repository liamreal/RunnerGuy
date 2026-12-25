package com.liamreal.ecs;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import org.mockito.Mockito;


class EntityManagerTest {
    private MockedStatic<IDGenerator> mockedIDGenerator;

    @BeforeEach
    void setUp() throws Exception {
        mockedIDGenerator = Mockito.mockStatic(IDGenerator.class);

        mockedIDGenerator
                .when(IDGenerator::next)
                .thenReturn(0);
    }

    @AfterEach
    public void tearDown() {
        mockedIDGenerator.close();
    }

    @Test
    void createEntity_addsEntityToManager() {
        EntityManager manager = new EntityManager();

        Entity entity = manager.createEntity();

        assertSame(entity, manager.getEntity(entity.getId()));
    }
    
    @Test
    void createEntity_assignsSpecifiedTag() {
        EntityManager manager = new EntityManager();

        Entity entity = manager.createEntity(Tag.PLAYER);

        assertEquals(Tag.PLAYER, entity.getTag());
    }
    
    @Test
    void createEntity_assignsDefaultTag_whenNoneSpecified() {
        EntityManager manager = new EntityManager();

        Entity entity = manager.createEntity();

        assertEquals(Tag.DEFAULT, entity.getTag());
    }

    @Test
    void createEntity_assignsUniqueIds() {
        EntityManager manager = new EntityManager();

        Entity first = manager.createEntity();
        // for second call
        mockedIDGenerator
                .when(IDGenerator::next)
                .thenReturn(1);
        Entity second = manager.createEntity();

        assertNotEquals(first.getId(), second.getId());
    }

    @Test
    void tryAddEntity_addsEntityWithNewId() {
        EntityManager manager = new EntityManager();
        Entity entity = new Entity(IDGenerator.next());

        Entity result = manager.tryAddEntity(entity);

        assertEquals(entity, manager.getEntity(entity.getId()));
        assertNull(result); // succeeded, no previous entity
    }

    @Test
    void tryAddEntity_returnsSameEntity_whenSameIdAlreadyExisted() {
        EntityManager manager = new EntityManager();
        Entity entity = manager.createEntity();
        Entity newEntity = new Entity(IDGenerator.next()); // using same id generator EntityManager uses

        Entity result = manager.tryAddEntity(newEntity);

        assertEquals(entity, manager.getEntity(entity.getId()));
        assertSame(result, entity); // another with same id existed so does not replace, returns what map currently stores
    }

    @Test
    void getEntityMap_initiallyEmpty() {
        EntityManager manager = new EntityManager();

        assertTrue(manager.getEntityMap().isEmpty());
    }

    @Test
    void getEntityCount_countsAllCreatedEntities() {
        EntityManager manager = new EntityManager();

        manager.createEntity();
        // for second call
        mockedIDGenerator
                .when(IDGenerator::next)
                .thenReturn(1);
        manager.createEntity();

        assertEquals(2, manager.getEntityCount());
    }
}