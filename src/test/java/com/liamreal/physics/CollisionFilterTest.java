package com.liamreal.physics;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import com.liamreal.ecs.Entity;
import com.liamreal.ecs.Tag;

public class CollisionFilterTest {

    @Test
    void hashSame_whenTagOrderSame() {
        CollisionFilter collisionFilterOne = new CollisionFilter(Tag.DEFAULT, Tag.PLAYER);
        CollisionFilter collisionFilterTwo = new CollisionFilter(Tag.DEFAULT, Tag.PLAYER);
        
        assertEquals(collisionFilterOne.hashCode(), collisionFilterTwo.hashCode());
    }
    
    // constructor overload to test Entity delegation -- no need to test anything else since rest of logic is in Tag constructor
    @Test
    void hashSame_whenEntityOrderSame() {
        Entity thisEntity = new Entity(0, Tag.DEFAULT);
        Entity otherEntity = new Entity(0, Tag.PLAYER);
        CollisionFilter collisionFilterOne = new CollisionFilter(thisEntity, otherEntity);
        CollisionFilter collisionFilterTwo = new CollisionFilter(thisEntity, otherEntity);

        assertEquals(collisionFilterOne.hashCode(), collisionFilterTwo.hashCode());
    }

    @Test
    void hashSame_whenTagOrderDifferent() {
        // only order is different
        CollisionFilter collisionFilterOne = new CollisionFilter(Tag.DEFAULT, Tag.PLAYER);
        CollisionFilter collisionFilterTwo = new CollisionFilter(Tag.PLAYER, Tag.DEFAULT);

        // hashcode should be commutative: (DEFAULT, PLAYER) == (PLAYER, DEFAULT)
        assertEquals(collisionFilterOne.hashCode(), collisionFilterTwo.hashCode());
    }

    @Test
    void hashDifferent_whenTagsDiffer() {
        CollisionFilter collisionFilterOne = new CollisionFilter(Tag.DEFAULT, Tag.PLAYER);
        CollisionFilter collisionFilterTwo = new CollisionFilter(Tag.DEFAULT, Tag.DEFAULT);

        assertNotEquals(collisionFilterOne.hashCode(), collisionFilterTwo.hashCode());
    }
}