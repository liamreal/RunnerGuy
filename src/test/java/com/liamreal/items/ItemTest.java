package com.liamreal.items;

import org.junit.jupiter.api.Test;

import com.liamreal.ecs.Entity;

import static org.junit.jupiter.api.Assertions.*;

public class ItemTest {
    private class TestItem implements Item {
        private boolean isFlagged = false;
        public boolean isFlagged() {
            return isFlagged;
        }
        public void use(Entity e) {
            isFlagged = true;
        }
    }

    @Test
    public void Item_createsTestImplementation() {
        Item item = new TestItem();

        assertFalse(item.isFlagged());
    }

    @Test
    public void use_updatesTestImplementation() {
        Item item = new TestItem();

        item.use(new Entity(0)); // use on dummy entity

        assertTrue(item.isFlagged());
    }
}