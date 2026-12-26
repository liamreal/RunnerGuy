package com.liamreal.components.items;

import org.junit.jupiter.api.Test;

import com.liamreal.ecs.Entity;
import com.liamreal.ecs.Tag;
import com.liamreal.items.AbstractItemTestHelper.TestSetTagItem;
import com.liamreal.items.AbstractItemTestHelper.TestEndlessItem;
import com.liamreal.items.Item;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

public class InventoryTest {
    @Test
    public void getItems_returnsAddedItemsList() {
        Entity entity = new Entity(0);
        Inventory inventory = new Inventory(entity);
        Item item = new TestSetTagItem(Tag.PLAYER);
        inventory.addItem(item);
        entity.add(inventory);
        
        assertEquals(List.of(item), entity.get(Inventory.class).getItems());
    }
    @Test
    public void constructor_throwsIllegalArgumentException_whenEntityIsNull() {
        RuntimeException ex = assertThrows(IllegalArgumentException.class,
                () -> new Inventory(null));

        assertTrue(ex.getMessage().contains("null"));
    }
    @Test
    public void useItems_removesFlaggedItems() {
        Entity entity = new Entity(0);
        Inventory inventory = new Inventory(entity);
        Item item = new TestSetTagItem(Tag.PLAYER);
        inventory.addItem(item);

        inventory.useItems();
        
        assertEquals(List.of(), inventory.getItems());
    }
    @Test
    public void useItems_doesNotRemoveNonFlaggedItems() {
        Entity entity = new Entity(0);
        Inventory inventory = new Inventory(entity);
        Item item = new TestEndlessItem();
        inventory.addItem(item);

        inventory.useItems();
        
        assertEquals(List.of(item), inventory.getItems());
    }
}