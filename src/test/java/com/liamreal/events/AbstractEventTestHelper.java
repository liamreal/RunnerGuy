package com.liamreal.events;

import com.liamreal.ecs.Entity;
import com.liamreal.ecs.EntityManager;
import com.liamreal.ecs.Tag;

public class AbstractEventTestHelper {
    // simple test item that sets an entity tag to the one the item holds
    public static class TestClearManagerEvent extends AbstractEvent {
        public TestClearManagerEvent() { }
        public void run(EntityManager entityManager) {
            entityManager.getEntityMap().clear();
            this.setComplete();
        }
    }
    // adds only one entity then completes
    public static class TestAddOneEntityOnlyManagerEvent extends AbstractEvent {
        private int id = 0;
        public TestAddOneEntityOnlyManagerEvent() { }
        public void run(EntityManager entityManager) {
            entityManager.tryAddEntity(new Entity(++id));
            this.setComplete();
        }
    }
    // endlessly adds one entity ever time it runs
    public static class TestEndlesslyAddOneEntityManagerEvent extends AbstractEvent {
        private int id = 0;
        public TestEndlesslyAddOneEntityManagerEvent() { }
        public void run(EntityManager entityManager) {
            entityManager.tryAddEntity(new Entity(++id));
            // never completes so will keep running
        }
    }
    // creates an already completed event
    public static class TestPrecompletedSetPlayerTagEvent extends AbstractEvent {
        private Entity entity;
        public TestPrecompletedSetPlayerTagEvent(Entity entity) {
            setComplete(); // complete on creation
        }
        public void run(EntityManager entityManager) {
            // implementation just to verify was never run
            entity.setTag(Tag.PLAYER);
        }
    }
}
