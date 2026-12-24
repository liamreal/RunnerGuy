package com.liamreal.events;

import com.liamreal.ecs.Entity;
import com.liamreal.ecs.EntityManager;
import com.liamreal.ecs.Event;

public class SpawnEvent implements Event {
    EntityManager entityManager;
    Entity entity;

    public SpawnEvent(EntityManager entityManager, Entity entity) {
        this.entityManager = entityManager;
        this.entity = entity;
    }

    public void run() {
        // spawn entity by adding to entity manager
        entityManager.tryAddEntity(entity);
    }
}
