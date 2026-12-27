package com.liamreal.events;

import com.liamreal.ecs.EntityManager;

public interface Event {
    boolean isComplete();
    void run(EntityManager entityManager);
}