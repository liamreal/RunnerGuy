package com.liamreal.components.items;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import com.liamreal.ecs.Component;
import com.liamreal.ecs.Entity;
import com.liamreal.items.Item;

// inventory just a container for items
public class Inventory implements Component {
    private final List<Item> items;
    private final Entity entity;

    public Inventory(Entity entity) {
        if (entity == null) { throw new IllegalArgumentException("Entity in Inventory was null!"); }
        this.items = new ArrayList<>();
        this.entity = entity;
    }

    // items dont need to be indexed, each InventorySystem run checks through all items, 
    // and an iterator can be used to remove them (such as how is done for DisposableSystem)
    public void addItem(Item item) {
        this.items.add(item);
    }

    public List<Item> getItems() { return this.items; }

    // inventory does
    public void useItems() {
        Iterator<Item> inventoryIt = this.items.iterator();
        while(inventoryIt.hasNext()) {
            Item item = inventoryIt.next();
            item.use(entity);
            // remove item from inventory
            if (item.isFlagged()) { inventoryIt.remove(); }
        }
    }
}
