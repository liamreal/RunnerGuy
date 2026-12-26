package com.liamreal.systems;

import java.util.Collection;

import com.liamreal.ecs.Entity;
import com.liamreal.components.items.Inventory;

public class InventorySystem {
    void use(Entity entity) {
        Inventory inventory = entity.get(Inventory.class);
        if (inventory == null) { return; }
        inventory.useItems();
    }
    public void use(Collection<Entity> entities) {
        for(Entity entity : entities) {
            use(entity);
        }
    }
}
