package com.liamreal.events;

import org.junit.jupiter.api.Test;
import java.util.List;
import com.liamreal.ecs.Entity;
import com.liamreal.ecs.EntityManager;
import com.liamreal.ecs.Tag;
import com.liamreal.events.AbstractEventTestHelper.TestAddOneEntityOnlyManagerEvent;
import com.liamreal.events.AbstractEventTestHelper.TestClearManagerEvent;
import com.liamreal.events.AbstractEventTestHelper.TestPrecompletedSetPlayerTagEvent;

import static org.junit.jupiter.api.Assertions.*;

public class AbstractEventTest {
    @Test
    public void constructor_recognisedAsEventInterface() {
        Event event = new TestClearManagerEvent();

        // confirm is an AbstractEvent
        assertInstanceOf(AbstractEvent.class, event);
    }

    @Test
    public void setComplete_completesEvent() {
        Event event = new TestClearManagerEvent();

        // run on dummy entity manager
        event.run(new EntityManager());

        // event should be competed as used according to implementation
        assertTrue(event.isComplete());
    }

    @Test
    public void run_clearsEntityManager_forTestClearManagerEvent() {
        Event event = new TestClearManagerEvent();
        EntityManager entityManager = new EntityManager();
        entityManager.tryAddEntity(new Entity(0));

        event.run(entityManager);

        assertTrue(entityManager.getEntityMap().isEmpty());
    }

    @Test
    public void run_appliesforListOfEvents() {
        List<Event> events = List.of(new TestClearManagerEvent(), new TestAddOneEntityOnlyManagerEvent());
        EntityManager entityManager = new EntityManager();
        entityManager.tryAddEntity(new Entity(40));

        for (Event event : events) {
            event.run(entityManager);
        }

        // ensure both events ran by checking size of map
        assertEquals(1, entityManager.getEntityCount());
        // only 1, ensure is not the original one added (should be cleared by clear event)
        assertNotEquals(40, entityManager.getEntityMap().values().toArray()[0]);
    }

    @Test
    void isComplete_returnsTrue_whenEventCompletedInConstructor_withoutRun() {
        Entity entity = new Entity(0, Tag.DEFAULT);
        Event event = new TestPrecompletedSetPlayerTagEvent(entity);

        assertTrue(event.isComplete());
    }
}