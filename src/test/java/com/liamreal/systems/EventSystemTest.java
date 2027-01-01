package com.liamreal.systems;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import com.liamreal.ecs.Entity;
import com.liamreal.ecs.EntityManager;
import com.liamreal.ecs.Tag;
import com.liamreal.events.Event;
import com.liamreal.events.AbstractEventTestHelper.*;

class EventSystemTest {
    @Test
    void run_completesEvent() {
        EventSystem eventSystem = new EventSystem();
        EntityManager entityManager = new EntityManager();
        Event event = new TestClearManagerEvent();
        eventSystem.add(event);

        eventSystem.run(entityManager);

        assertTrue(event.isComplete());
    }

    @Test
    void run_completesOneTimeEvent_onlyOnce() {
        EventSystem eventSystem = new EventSystem();
        EntityManager entityManager = new EntityManager();
        Event event = new TestAddOneEntityOnlyManagerEvent();
        eventSystem.add(event);

        eventSystem.run(entityManager);
        eventSystem.run(entityManager);

        assertEquals(1, entityManager.getEntityCount());
    }

    @Test
    void run_neverCompletesEndlessEvent() {
        EventSystem eventSystem = new EventSystem();
        EntityManager entityManager = new EntityManager();
        Event event = new TestEndlesslyAddOneEntityManagerEvent();
        eventSystem.add(event);

        eventSystem.run(entityManager);
        eventSystem.run(entityManager);

        assertFalse(event.isComplete());
        assertEquals(2, entityManager.getEntityCount());
    }

    @Test
    void run_neverCalled_whenEvent_isCompletedOnCreation() {
        EventSystem eventSystem = new EventSystem();
        EntityManager entityManager = new EntityManager();
        Entity entity = new Entity(0, Tag.DEFAULT);
        Event event = new TestPrecompletedSetPlayerTagEvent(entity);
        eventSystem.add(event);

        eventSystem.run(entityManager);

        // tag was never changed from what we set
        assertEquals(Tag.DEFAULT, entity.getTag());
    }

    @Test
    void run_doesNotRunEvents_whenEventSystemCleared() {
        EventSystem eventSystem = new EventSystem();
        EntityManager entityManager = new EntityManager();
        Entity entity = new Entity(0, Tag.DEFAULT);
        Event event = new TestPrecompletedSetPlayerTagEvent(entity);
        eventSystem.add(event);
        eventSystem.clear();

        eventSystem.run(entityManager);

        // tag was never changed since was cleared
        assertEquals(Tag.DEFAULT, entity.getTag());
    }
}