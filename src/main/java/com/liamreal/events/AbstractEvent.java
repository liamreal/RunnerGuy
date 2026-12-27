package com.liamreal.events;

import com.liamreal.ecs.EntityManager;

public abstract class AbstractEvent implements Event {
    protected boolean isComplete = false;
    public boolean isComplete() { return isComplete; }
    protected void setComplete() { isComplete = true; }
    @Override
    public abstract void run(EntityManager entityManager);
}
