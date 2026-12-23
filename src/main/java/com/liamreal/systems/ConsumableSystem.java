package com.liamreal.systems;

import java.util.Collection;
import com.liamreal.ecs.Entity;
import com.liamreal.ecs.SystemUtils;
import com.liamreal.physics.Collision;
import com.liamreal.components.cleanup.Disposable;
import com.liamreal.components.items.Consumable;
import com.liamreal.components.items.Inventory;

public class ConsumableSystem {
    void pickup(Entity thisEntity, Entity otherEntity) {
        if (thisEntity.has(Inventory.class) && otherEntity.has(Consumable.class)) {
            if (otherEntity.has(Disposable.class)) { return; } // do not consume if already consumed
            Inventory thisInventory = thisEntity.get(Inventory.class);
            Consumable otherConsumable = otherEntity.get(Consumable.class);
            thisInventory.addItem(otherConsumable.getItem()); // add item to inventory
            otherEntity.add(new Disposable()); // flag consumable to be disposed
        }
    }
    public void consume(Collection<Collision> collisions) {
        for(Collision collision : collisions) {
            // execute pickup operation on collision
            SystemUtils.execute(this::pickup, collision);
        }
    }
}
