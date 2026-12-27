package com.liamreal.events;

import com.liamreal.ecs.Entity;
import com.liamreal.ecs.EntityManager;

public class SpawnEvent extends AbstractEvent {
    Entity entity;
    public SpawnEvent(Entity entity) {
        this.entity = entity;
    }
    public void run(EntityManager entityManager) {
        if (isComplete()) { return; }
        // spawn entity by adding to entity manager
        entityManager.tryAddEntity(entity);
        setComplete();
    }
}
