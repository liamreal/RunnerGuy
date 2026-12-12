package com.liamreal.physics;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import com.liamreal.ecs.Entity;
import com.liamreal.ecs.Tag;

public class CollisionFilterTest {

    @Test
    void CollisionFilter_hashSame_whenTagOrderDifferent() {
        // only order is different
        CollisionFilter collisionFilterOne = new CollisionFilter(Tag.DEFAULT, Tag.PLAYER);
        CollisionFilter collisionFilterTwo = new CollisionFilter(Tag.PLAYER, Tag.DEFAULT);

        // hashcode should be additive
        assertEquals(collisionFilterOne.hashCode(), collisionFilterTwo.hashCode());
    }

    // same as above but testing constructor overload
    @Test
    void CollisionFilter_hashSame_whenEntityOrderDifferent() {
        Entity thisEntity = new Entity(0, Tag.DEFAULT);
        Entity otherEntity = new Entity(0, Tag.PLAYER);
        CollisionFilter collisionFilterOne = new CollisionFilter(thisEntity, otherEntity);
        CollisionFilter collisionFilterTwo = new CollisionFilter(otherEntity, thisEntity);

        assertEquals(collisionFilterOne.hashCode(), collisionFilterTwo.hashCode());
    }
}