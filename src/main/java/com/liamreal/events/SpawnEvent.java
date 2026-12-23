package com.liamreal.events;

import com.liamreal.ecs.Entity;
import com.liamreal.ecs.EntityManager;
import com.liamreal.ecs.Event;

public class SpawnEvent implements Event {
    EntityManager entityManager;

    SpawnEvent(EntityManager entityManager, Entity entity) {
    }

    public void run() {

    }
}
