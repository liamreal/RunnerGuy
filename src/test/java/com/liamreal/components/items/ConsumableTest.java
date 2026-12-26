package com.liamreal.components.items;

import org.junit.jupiter.api.Test;

import com.liamreal.ecs.Entity;
import com.liamreal.ecs.Tag;
import com.liamreal.items.AbstractItemTestHelper.TestSetTagItem;
import com.liamreal.items.Item;

import static org.junit.jupiter.api.Assertions.*;

public class ConsumableTest {
    @Test
    public void getItem_returnsInitItem() {
        Entity entity = new Entity(0);
        Item item = new TestSetTagItem(Tag.PLAYER);
        Consumable consumable = new Consumable(item);
        entity.add(consumable);
        
        assertEquals(item, entity.get(Consumable.class).getItem());
    }
    @Test
    public void constructor_throwsIllegalArgumentException_whenItemIsNull() {
        RuntimeException ex = assertThrows(IllegalArgumentException.class,
                () -> new Consumable(null));

        assertTrue(ex.getMessage().contains("null"));
    }
}