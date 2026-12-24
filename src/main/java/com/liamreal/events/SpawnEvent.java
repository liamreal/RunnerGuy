package com.liamreal.events;

import com.liamreal.ecs.Entity;
import com.liamreal.ecs.EntityManager;
import com.liamreal.ecs.Event;

public class SpawnEvent implements Event {
    Entity entity;

    public SpawnEvent(Entity entity) {
        this.entity = entity;
    }

    public void run(EntityManager entityManager) {
        // spawn entity by adding to entity manager
        entityManager.tryAddEntity(entity);
    }
}
