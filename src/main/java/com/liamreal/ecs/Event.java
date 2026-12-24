package com.liamreal.ecs;

public interface Event {
    void run(EntityManager entityManager);
}
