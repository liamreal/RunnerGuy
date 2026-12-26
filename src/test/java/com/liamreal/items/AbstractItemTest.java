package com.liamreal.items;

import org.junit.jupiter.api.Test;
import java.util.List;
import com.liamreal.components.physics.Transform;
import com.liamreal.ecs.Entity;
import com.liamreal.ecs.Tag;

import static org.junit.jupiter.api.Assertions.*;
import static com.liamreal.items.AbstractItemTestHelper.*;

public class AbstractItemTest {
    @Test
    public void constructor_recognisedAsItemInterface() {
        Item item = new TestSetTagItem(Tag.PLAYER);

        // confirm is an AbstractItem
        assertInstanceOf(AbstractItem.class, item);
    }

    @Test
    public void setFlagged_flagsItem() {
        Item item = new TestSetTagItem(Tag.PLAYER);

        // use item on dummy entity
        item.use(new Entity(0));

        // item should have been flagged as used according to implementation
        assertTrue(item.isFlagged());
    }

    @Test
    public void use_changesTag_forTestSetTagItem() {
        Item item = new TestSetTagItem(Tag.PLAYER);
        Entity entity = new Entity(0, Tag.DEFAULT);

        item.use(entity);

        assertEquals(Tag.PLAYER, entity.getTag());
    }

    @Test
    public void use_appliesforListOfItems() {
        Transform transform = new Transform(null);
        List<Item> items = List.of(new TestSetTagItem(Tag.PLAYER), new TestAddComponentItem(transform));
        Entity entity = new Entity(0, Tag.DEFAULT);

        for (Item item : items) {
            item.use(entity);
        }

        // ensure both items used by checking what they changed
        assertEquals(Tag.PLAYER, entity.getTag());
        assertEquals(transform, entity.get(Transform.class));
    }
}