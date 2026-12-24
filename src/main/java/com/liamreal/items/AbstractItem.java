package com.liamreal.items;

import com.liamreal.ecs.Entity;

public abstract class AbstractItem implements Item {
    protected boolean isFlagged = false;
    public boolean isFlagged() { return this.isFlagged; }
    protected void setFlagged() { isFlagged = true; }
    @Override
    public abstract void use(Entity entity);
}
