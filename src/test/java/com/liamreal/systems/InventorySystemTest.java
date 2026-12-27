package com.liamreal.systems;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;

import com.liamreal.components.cleanup.Disposable;
import com.liamreal.components.items.Inventory;
import com.liamreal.ecs.Entity;
import com.liamreal.ecs.EntityManager;
import com.liamreal.ecs.Tag;
import com.liamreal.items.Item;
import com.liamreal.items.AbstractItemTestHelper.*;

class InventorySystemTest {
    @Test
    void use_ignoresNullInventory() {
        Entity entity = new Entity(0);
        InventorySystem inventorySystem = new InventorySystem();
        EntityManager entityManager = new EntityManager();
        entityManager.tryAddEntity(entity);

        inventorySystem.use(entity);

        assertNull(entity.get(Inventory.class));
    }

    @Test
    void use_usesItem() {
        Entity entity = new Entity(0, Tag.DEFAULT);
        Inventory inventory = new Inventory(entity);
        inventory.addItem(new TestSetTagItem(Tag.PLAYER));
        entity.add(inventory);
        InventorySystem inventorySystem = new InventorySystem();

        inventorySystem.use(entity);

        assertEquals(Tag.PLAYER, entity.getTag());
    }

    @Test
    void use_usesAllItemsForCollectionOfEntities() {
        Entity entityOne = new Entity(0, Tag.DEFAULT);
        Entity entityTwo = new Entity(1, Tag.DEFAULT);
        // add inventories
        Inventory inventoryOne = new Inventory(entityOne);
        entityOne.add(inventoryOne);
        Inventory inventoryTwo = new Inventory(entityTwo);
        entityTwo.add(inventoryTwo);
        // add items to inventories
        inventoryOne.addItem(new TestSetTagItem(Tag.PLAYER));
        inventoryTwo.addItem(new TestSetTagItem(Tag.ENEMY));
        Disposable disposable = new Disposable();
        inventoryTwo.addItem(new TestAddComponentItem(disposable));
        InventorySystem inventorySystem = new InventorySystem();

        inventorySystem.use(List.of(entityOne, entityTwo));

        assertEquals(Tag.PLAYER, entityOne.getTag());
        assertEquals(Tag.ENEMY, entityTwo.getTag());
        assertSame(disposable, entityTwo.get(Disposable.class));
    }
}