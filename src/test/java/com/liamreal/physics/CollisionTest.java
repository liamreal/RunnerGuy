package com.liamreal.physics;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import com.liamreal.components.physics.Collider;
import com.liamreal.components.physics.Transform;
import com.liamreal.components.physics.Velocity;
import com.liamreal.ecs.Entity;
import com.liamreal.physics.shapes.Circle;
import com.liamreal.util.Vector2f;

public class CollisionTest {
    private static final double DELTA = 0.0001;
    
    // helper method to easily create entity
    private Entity createEntity(
            int id,
            Vector2f position,
            double speed,
            double colliderLength
        ) {

        Entity entity = new Entity(id);
        Transform transform = new Transform(position);
        Velocity velocity = new Velocity(0);
        Collider collider = new Collider(new Circle(position, colliderLength));

        entity.add(transform);
        entity.add(velocity);
        entity.add(collider);

        return entity;
    }

    // shorter one for where component fields dont matter
    private Entity createEntity(
            int id
        ) {
        return this.createEntity(id, new Vector2f(), 0, 0);
    }

    // ==============================
    // ======= entity getters =======
    // ==============================

    @Test
    void getters_returnCorrectEntities() {
        Entity thisEntity = this.createEntity(1); // using helper method to assign all necessary components
        Entity otherEntity = this.createEntity(2);

        Collision collision = new Collision(thisEntity, otherEntity);

        assertEquals(thisEntity, collision.getThisEntity());
        assertEquals(otherEntity, collision.getOtherEntity());
    }

    // ==================
    // === hashCode() ===
    // ==================
    
    @Test
    void hashCode_notSameWithDifferentEntities_sameAddition() {
        Entity entity1 = this.createEntity(1);
        Entity entity2 = this.createEntity(2);
        Entity entity3 = this.createEntity(3);
        Entity entity4 = this.createEntity(4);

        Collision collisionOne = new Collision(entity1, entity4);
        Collision collisionTwo = new Collision(entity2, entity3);

        // hashCode should not be 1 + 4 or 2 + 3 because they obviously overlap (both are 5)
        assertNotEquals(collisionOne.hashCode(), collisionTwo.hashCode());
    }

    // ===============================
    // === hasRequiredComponents() ===
    // ===============================

    @Test
    void hasRequiredComponents_returnsTrueWhenAllComponentsExist() {
        Entity entity = this.createEntity(1);

        assertTrue(Collision.hasRequiredComponents(entity));
    }

    @Test
    void hasRequiredComponents_returnsFalseWhenTransformMissing() {
        Entity entity = new Entity(1);
        entity.add(new Velocity(0));
        entity.add(new Collider(new Circle(new Vector2f(), 0)));

        assertFalse(Collision.hasRequiredComponents(entity));
    }

    @Test
    void hasRequiredComponents_returnsFalseWhenVelocityMissing() {
        Entity entity = new Entity(1);
        entity.add(new Transform(new Vector2f(0, 0)));
        entity.add(new Collider(new Circle(new Vector2f(), 1)));

        assertFalse(Collision.hasRequiredComponents(entity));
    }

    @Test
    void hasRequiredComponents_returnsFalseWhenColliderMissing() {
        Entity entity = new Entity(1);
        entity.add(new Transform(new Vector2f(0, 0)));
        entity.add(new Velocity(0));

        assertFalse(Collision.hasRequiredComponents(entity));
    }

    
    // ===============================
    // ========= Constructor =========
    // ===============================


    @Test
    void constructor_storesEntities() {
        Entity entityOne = this.createEntity(1, new Vector2f(50, 60), 20, 5);
        Entity entityTwo = this.createEntity(2, new Vector2f(30, 30), 5, 2);

        Collision collision = new Collision(entityOne, entityTwo);

        assertSame(entityOne, collision.getThisEntity());
        assertSame(entityTwo, collision.getOtherEntity());
    }

    @Test
    void constructor_throwsWhenThisEntityIsMissingComponents() {
        Entity entityOne = new Entity(1);
        Entity entityTwo = this.createEntity(2, new Vector2f(30, 30), 5, 2);

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> new Collision(entityOne, entityTwo)
        );

        assertTrue(
                exception.getMessage().contains("missing required components")
        );
    }

    @Test
    void constructor_throwsWhenOtherEntityIsMissingComponents() {
        Entity entityOne = this.createEntity(1, new Vector2f(50, 60), 20, 5);
        Entity entityTwo = new Entity(2);

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> new Collision(entityOne, entityTwo)
        );

        assertTrue(
                exception.getMessage().contains("missing required components")
        );
    }




    // ========================================================
    // ======================= equals() =======================
    // ========================================================

    @Test
    void equals_returnsFalse_forNull() {
        Entity entityOne = this.createEntity(1, new Vector2f(50, 60), 20, 5);
        Entity entityTwo = this.createEntity(2, new Vector2f(30, 30), 5, 2);

        Collision collision = new Collision(entityOne, entityTwo);

        assertFalse(collision.equals(null)); // testing collision obj equals null
    }

    @Test
    void equals_returnsFalse_forDifferentClass() {
        Entity entityOne = this.createEntity(1, new Vector2f(50, 60), 20, 5);
        Entity entityTwo = this.createEntity(2, new Vector2f(30, 30), 5, 2);

        Collision collision = new Collision(entityOne, entityTwo);

        assertFalse(collision.equals("not a collision")); // testing collision obj equals string obj
    }

    @Test
    public void equals_returnsTrue_forSameEntityPair() {
        Entity entityOne = this.createEntity(1, new Vector2f(50, 60), 20, 5);
        Entity entityTwo = this.createEntity(2, new Vector2f(30, 30), 5, 2);

        Collision collisionOne = new Collision(entityOne, entityTwo);
        Collision collisionTwo = new Collision(entityOne, entityTwo);

        assertEquals(collisionOne, collisionTwo);
        assertEquals(collisionTwo, collisionOne);
    }

    @Test
    public void equals_returnsTrue_forSameEntityPairWhenEntitiesAreInDifferentOrder() {
        Entity entityOne = this.createEntity(1, new Vector2f(50, 60), 20, 5);
        Entity entityTwo = this.createEntity(2, new Vector2f(30, 30), 5, 2);

        Collision collisionOne = new Collision(entityOne, entityTwo);
        Collision collisionTwo = new Collision(entityTwo, entityOne);

        assertEquals(collisionOne, collisionTwo);
        assertEquals(collisionTwo, collisionOne);
    }

    @Test
    void equals_returnsFalse_forDifferentEntityPair() {
        Entity entityOne = this.createEntity(1, new Vector2f(50, 60), 20, 5);
        Entity entityTwo = this.createEntity(2, new Vector2f(30, 30), 5, 2);
        Entity entityThree = this.createEntity(3, new Vector2f(100, 100), 2, 1);

        Collision collisionOne = new Collision(entityOne, entityTwo);
        Collision collisionTwo = new Collision(entityOne, entityThree);

        assertNotEquals(collisionOne, collisionTwo);
    }


    // =========================================================
    // ======================== check() ========================
    // =========================================================

    @Test
    void check_returnsFalse_whenEntitiesAreFarApart() {
        Entity entityOne = this.createEntity(1, new Vector2f(50, 60), 20, 5);
        Entity entityTwo = this.createEntity(2, new Vector2f(30, 30), 5, 2);

        Collision collision = new Collision(entityOne, entityTwo);

        assertFalse(collision.check());
    }

    @Test
    void check_returnsTrue_whenEntitiesOverlap() {
        Entity entityOne = this.createEntity(1, new Vector2f(50, 60), 20, 5);
        Entity entityTwo = this.createEntity(2, new Vector2f(50, 60), 20, 5);

        Collision collision = new Collision(entityOne, entityTwo);

        assertTrue(collision.check());
    }

    @Test
    void check_returnsTrue_whenEntitiesAreExactlyTouching() {
        Entity entityOne = this.createEntity(1, new Vector2f(0, 0), 0, 5);
        Entity entityTwo = this.createEntity(2, new Vector2f(10, 0), 0, 5);

        Collision collision = new Collision(entityOne, entityTwo);

        assertTrue(collision.check());
    }

    @Test
    void check_returnsFalse_whenEntitiesAreJustOutsideCollisionDistance() {
        Entity entityOne = this.createEntity(1, new Vector2f(0, 0), 0, 5);
        Entity entityTwo = this.createEntity(2, new Vector2f(11, 0), 0, 5);

        Collision collision = new Collision(entityOne, entityTwo);

        assertFalse(collision.check());
    }
    

    // =========================================================
    // ======================= resolve() =======================
    // =========================================================

    @Test
    void resolve_forceSeparatesEntities_whenVelocityDifferenceIsSmall() {
        Entity entityOne = this.createEntity(1, new Vector2f(0, 0), 0, 1);
        Entity entityTwo = this.createEntity(2, new Vector2f(1, 0), 0, 1);
        Collision collision = new Collision(entityOne, entityTwo);

        // MUST REFLECT INPUT CONDITIONS
        collision.resolve(
            new Vector2f(-1, 0),    // impact vector = thisPosition - otherPosition => (0, 0) - (1, 0) = (-1, 0)
            -1,                       // overlap = distance - sumLengths => sqrt((-1)^2 + 0^2) - (1 + 1) = sqrt(1) - 2 = -1
            2              // thisLength + otherLength => 1 + 1 = 2
        );
        Vector2f positionOne =
                entityOne.get(Transform.class).getPosition();
        Vector2f positionTwo =
                entityTwo.get(Transform.class).getPosition();

        // compare two entities positions given margin of error, we do multiple asserts so can have margin of error
        //      -- okay to do here because each assert is only part of full thing we are testing (collision resolved and moved them)
        assertEquals(2.0, positionOne.getX(), DELTA);
        assertEquals(1.5, positionOne.getY(), DELTA);
        assertEquals(-1.0, positionTwo.getX(), DELTA);
        assertEquals(-1.5, positionTwo.getY(), DELTA);
    }

    @Test
    void test_check_handlesCollidingEntitiesWithZeroVelocity() {
        Entity entityOne = this.createEntity(1, new Vector2f(0, 0), 0, 1);
        Entity entityTwo = this.createEntity(2, new Vector2f(1, 0), 0, 1);

        Collision collision = new Collision(entityOne, entityTwo);

        assertTrue(collision.check());
    }

    @Test
    void test_check_handlesCollidingEntitiesAtSamePosition() {
        Entity entityOne = this.createEntity(1);
        Entity entityTwo = this.createEntity(2);

        Collision collision = new Collision(entityOne, entityTwo);

        assertTrue(collision.check());
    }
}