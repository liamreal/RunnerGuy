package com.liamreal.events;

import org.junit.jupiter.api.Test;
import com.liamreal.ecs.EntityManager;

import static org.junit.jupiter.api.Assertions.*;

public class EventTest {
    private class TestEvent implements Event {
        private boolean isComplete = false;
        public boolean isComplete() {
            return isComplete;
        }
        public void run(EntityManager entityManager) {
            isComplete = true;
        }
    }

    @Test
    public void Event_createsTestImplementation() {
        Event event = new TestEvent();

        assertFalse(event.isComplete());
    }

    @Test
    public void use_updatesTestImplementation() {
        Event event = new TestEvent();

        event.run(new EntityManager()); // use on dummy entity manager

        assertTrue(event.isComplete());
    }
}