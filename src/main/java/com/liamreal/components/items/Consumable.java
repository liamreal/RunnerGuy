package com.liamreal.components.items;

import com.liamreal.ecs.Component;
import com.liamreal.items.Item;

public class Consumable implements Component {
    private Item item;

    public Consumable(Item item) {
        if (item == null) { throw new IllegalArgumentException("Item in Consumable component constructor was null!"); }
        this.item = item;
    }

    public Item getItem() { return item; }
}
