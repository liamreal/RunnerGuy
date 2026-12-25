package com.liamreal.items;

import org.junit.jupiter.api.Test;

import com.liamreal.components.physics.Transform;
import com.liamreal.ecs.Component;
import com.liamreal.ecs.Entity;
import com.liamreal.ecs.Tag;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;


public class AbstractItemTest {
    // simple test item that sets an entity tag to the one the item holds
    private class TestSetTagItem extends AbstractItem {
        private Tag tag;
        public TestSetTagItem(Tag tag) {
            this.tag = tag;
        }
        public void use(Entity e) {
            e.setTag(this.tag);
            this.setFlagged();
        }
    }
    // simple test item that adds a component to an entity
    private class TestAddComponentItem extends AbstractItem {
        private Component component;
        public TestAddComponentItem(Component component) {
            this.component = component;
        }
        public void use(Entity e) {
            e.add(component);
            this.setFlagged();
        }
    }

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