package com.liamreal.items;

import com.liamreal.ecs.Component;
import com.liamreal.ecs.Entity;
import com.liamreal.ecs.Tag;

public class AbstractItemTestHelper {
    // simple test item that sets an entity tag to the one the item holds
    public static class TestSetTagItem extends AbstractItem {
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
    public static class TestAddComponentItem extends AbstractItem {
        private Component component;
        public TestAddComponentItem(Component component) {
            this.component = component;
        }
        public void use(Entity e) {
            e.add(component);
            this.setFlagged();
        }
    }
    // this item never ends use
    public static class TestEndlessItem extends AbstractItem {
        public TestEndlessItem() {}
        public void use(Entity e) {
            // does not flag -- endless
            return;
        }
    }
}
