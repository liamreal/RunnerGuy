package com.liamreal.systems;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.mockito.MockedStatic;
import org.mockito.Mockito;

import com.liamreal.components.cleanup.Disposable;
import com.liamreal.ecs.Entity;
import com.liamreal.ecs.EntityManager;
import com.liamreal.ecs.IDGenerator;

public class DisposableSystemTest {
    private MockedStatic<IDGenerator> mockedIDGenerator;
    private EntityManager manager;
    private Entity disposableEntity;
    private DisposableSystem system;

    @BeforeEach
    void setUp() throws Exception {
        mockedIDGenerator = Mockito.mockStatic(IDGenerator.class);
        mockedIDGenerator
                .when(IDGenerator::next)
                .thenReturn(0);
        manager = new EntityManager();
        disposableEntity = new Entity(0);
        disposableEntity.add(new Disposable());
        system = new DisposableSystem();
    }

    @AfterEach
    public void tearDown() {
        mockedIDGenerator.close();
    }

    @Test
    void dispose_removesDiposableEntityFromEntityManager() {
        manager.tryAddEntity(disposableEntity);

        system.dispose(manager);

        assertNull(manager.getEntity(disposableEntity.getId()));
    }

    @Test
    void dispose_doesNotRemove_entityWithoutDisposable() {
        Entity entity = new Entity(0);
        manager.tryAddEntity(entity);

        system.dispose(manager);

        assertEquals(entity, manager.getEntity(entity.getId()));
    }
}