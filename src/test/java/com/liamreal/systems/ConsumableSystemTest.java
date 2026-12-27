package com.liamreal.systems;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import org.junit.jupiter.api.Test;

import com.liamreal.components.cleanup.Disposable;
import com.liamreal.components.items.Consumable;
import com.liamreal.components.items.Inventory;
import com.liamreal.ecs.Entity;
import com.liamreal.ecs.Tag;
import com.liamreal.items.AbstractItemTestHelper.TestSetTagItem;
import com.liamreal.items.Item;

class ConsumableSystemTest {
    @Test
    void consume_addsItemToInventory_whenHasRequiredComponents() {
        Entity thisEntity = new Entity(1);
        Entity otherEntity = new Entity(2);
        Inventory inventory = new Inventory(thisEntity);
        thisEntity.add(inventory);
        Item item = new TestSetTagItem(Tag.PLAYER);
        otherEntity.add(new Consumable(item));
        ConsumableSystem consumableSystem = new ConsumableSystem();

        // consume item, so add to inventory
        consumableSystem.consume(thisEntity, otherEntity);

        assertEquals(List.of(item), inventory.getItems());
    }
    
    @Test
    void consume_makesItemDisposable() {
        Entity thisEntity = new Entity(1);
        Entity otherEntity = new Entity(2);
        Inventory inventory = new Inventory(thisEntity);
        thisEntity.add(inventory);
        Item item = new TestSetTagItem(Tag.PLAYER);
        otherEntity.add(new Consumable(item));
        ConsumableSystem consumableSystem = new ConsumableSystem();

        consumableSystem.consume(thisEntity, otherEntity);

        assertNotNull(otherEntity.get(Disposable.class));
    }

    @Test
    void consume_doesNotAddItemToInventory_whenConsumableNull() {
        Entity thisEntity = new Entity(1);
        Entity otherEntity = new Entity(2);
        Inventory inventory = new Inventory(thisEntity);
        thisEntity.add(inventory);
        ConsumableSystem consumableSystem = new ConsumableSystem();

        consumableSystem.consume(thisEntity, otherEntity);

        assertTrue(inventory.getItems().isEmpty());
    }

    @Test
    void consume_doesNotConsumeItem_whenInventoryNull() {
        Entity thisEntity = new Entity(1);
        Entity otherEntity = new Entity(2);
        Item item = new TestSetTagItem(Tag.PLAYER);
        otherEntity.add(new Consumable(item));
        ConsumableSystem consumableSystem = new ConsumableSystem();

        consumableSystem.consume(thisEntity, otherEntity);

        assertFalse(item.isFlagged());
    }

    @Test
    void consume_doesNotConsumeItem_ifAlreadyDisposed() {
        Entity thisEntity = new Entity(1);
        Entity otherEntity = new Entity(2);
        Inventory inventory = new Inventory(thisEntity);
        thisEntity.add(inventory);
        Item item = new TestSetTagItem(Tag.PLAYER);
        otherEntity.add(new Consumable(item));
        otherEntity.add(new Disposable());
        ConsumableSystem consumableSystem = new ConsumableSystem();

        consumableSystem.consume(thisEntity, otherEntity);

        assertTrue(inventory.getItems().isEmpty());
    }

    @Test
    void consume_itemNotFlagged_whenInventoryMissing_fromThisEntity() {
        Entity thisEntity = new Entity(1);
        Entity otherEntity = new Entity(2);
        Item item = new TestSetTagItem(Tag.PLAYER);
        otherEntity.add(new Consumable(item));
        ConsumableSystem consumableSystem = new ConsumableSystem();

        consumableSystem.consume(thisEntity, otherEntity);

        assertFalse(item.isFlagged());
    }
    
    @Test
    void consume_inventoryEmpty_whenConsumableMissing_fromOtherEntity() {
        Entity thisEntity = new Entity(1);
        Entity otherEntity = new Entity(2);
        Inventory inventory = new Inventory(thisEntity);
        thisEntity.add(inventory);
        ConsumableSystem consumableSystem = new ConsumableSystem();

        consumableSystem.consume(thisEntity, otherEntity);

        assertTrue(inventory.getItems().isEmpty());
    }
    
    @Test
    void consume_doesNothing_whenComponentsAreIncorrectOrder() {
        // this is consumable, other is inventory
        Entity thisEntity = new Entity(1);
        Entity otherEntity = new Entity(2);
        Item item = new TestSetTagItem(Tag.PLAYER);
        thisEntity.add(new Consumable(item));
        Inventory inventory = new Inventory(otherEntity);
        otherEntity.add(inventory);
        ConsumableSystem consumableSystem = new ConsumableSystem();

        consumableSystem.consume(thisEntity, otherEntity);

        assertFalse(item.isFlagged());
        assertTrue(inventory.getItems().isEmpty());
    }
    
    @Test
    void consume_throwsIllegalStateException_whenThisEntityHasBothInventoryAndConsumableComponent() {
        // this is consumable, other is inventory
        Entity thisEntity = new Entity(1);
        Inventory thisInventory = new Inventory(thisEntity);
        thisEntity.add(thisInventory);
        Item thisItem = new TestSetTagItem(Tag.PLAYER);
        thisEntity.add(new Consumable(thisItem));
        Entity otherEntity = new Entity(2);
        Item otherItem = new TestSetTagItem(Tag.PLAYER);
        otherEntity.add(new Consumable(otherItem));
        ConsumableSystem consumableSystem = new ConsumableSystem();

        RuntimeException ex = assertThrows(IllegalStateException.class,
                () -> consumableSystem.consume(thisEntity, otherEntity));
        assertTrue(ex.getMessage().contains("Inventory and Consumable"));
    }

    @Test
    void consume_throwsIllegalStateException_whenOtherEntityHasBothInventoryAndConsumableComponent() {
        // this is consumable, other is inventory
        Entity thisEntity = new Entity(1);
        Inventory thisInventory = new Inventory(thisEntity);
        thisEntity.add(thisInventory);
        Entity otherEntity = new Entity(2);
        Inventory otherInventory = new Inventory(otherEntity);
        otherEntity.add(otherInventory);
        Item otherItem = new TestSetTagItem(Tag.PLAYER);
        otherEntity.add(new Consumable(otherItem));
        ConsumableSystem consumableSystem = new ConsumableSystem();

        RuntimeException ex = assertThrows(IllegalStateException.class,
                () -> consumableSystem.consume(thisEntity, otherEntity));
        assertTrue(ex.getMessage().contains("Inventory and Consumable"));
    }
}