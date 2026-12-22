package com.liamreal.components.items;

import java.util.HashMap;
import java.util.Map;

import com.liamreal.ecs.Component;
import com.liamreal.items.Item;


// change this to be O(1), using id
public class Inventory implements Component {
    Map<String, Item> items;

    public Inventory() {
        this.items = new HashMap<String, Item>();
    }

    // make this work
    public void addItem(Item item) {
        // add the item to the map by id (since ids are unique)
        this.items.put(null, item);
    }
}
