package com.liamreal.items;

import com.liamreal.components.combat.Health;
import com.liamreal.ecs.Entity;
import com.liamreal.ecs.EntityManager;

public class HealthItem extends AbstractItem {
    private int healing;

    public HealthItem(int healing) {
        this.healing = healing;
    }

    public void use(EntityManager em, Entity e) {
        if (isFlagged()) { return; }
        Health health = e.get(Health.class);
        if (health == null) { return; }
        health.heal(healing);
        isFlagged = true;
    }
}
