package com.liamreal.ecs;

public interface Event {
    boolean isComplete();
    void run(EntityManager entityManager);
}