package com.liamreal.items;

import com.liamreal.ecs.Entity;

public interface Item {
    public boolean isFlagged();
    public void use(Entity entity);
}
