package com.liamreal.items;

import com.liamreal.ecs.Entity;
import com.liamreal.ecs.EntityManager;

public abstract class AbstractItem implements Item {
    protected boolean isFlagged = false;
    public boolean isFlagged() { return this.isFlagged; }
    protected void setFlagged() { isFlagged = true; }
    public abstract void use(EntityManager entityManager, Entity entity);
}
