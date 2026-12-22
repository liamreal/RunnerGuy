package com.liamreal.components.items;

import java.util.ArrayList;
import java.util.List;
import com.liamreal.ecs.Component;
import com.liamreal.items.Item;

// inventory just a container for items
public class Inventory implements Component {
    private List<Item> items;

    public Inventory() {
        this.items = new ArrayList<>();
    }

    // items dont need to be indexed, each InventorySystem run checks through all items, 
    // and an iterator can be used to remove them (such as how is done for DisposableSystem)
    public void addItem(Item item) {
        this.items.add(item);
    }

    public List<Item> getItems() { return this.items; }
}
