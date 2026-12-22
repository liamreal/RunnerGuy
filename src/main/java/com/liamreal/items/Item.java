package com.liamreal.items;

import com.liamreal.ecs.Entity;
import com.liamreal.ecs.EntityManager;

public interface Item {
    public boolean isFlagged();
    public void use(EntityManager entityManager, Entity entity);
}
