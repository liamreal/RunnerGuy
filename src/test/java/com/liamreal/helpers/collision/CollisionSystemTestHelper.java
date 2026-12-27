package com.liamreal.helpers.collision;

import com.liamreal.components.physics.Collider;
import com.liamreal.components.physics.Transform;
import com.liamreal.components.physics.Velocity;
import com.liamreal.ecs.Entity;
import com.liamreal.ecs.Tag;
import com.liamreal.physics.shapes.Circle;
import com.liamreal.util.Vector2f;

public class CollisionSystemTestHelper {
    private static void addComponents(Entity entity, double x, double y, boolean isRigid) {
        entity.add(new Transform(x, y));
        entity.add(new Velocity(0));
        entity.add(new Collider(new Circle(new Vector2f(0, 0), 1), isRigid));
    }
    private static void addComponents(Entity entity, double x, double y) {
        addComponents(entity, x, y, true);
    }

    public static Entity createEntity(int id, double x, double y) {
        return createEntity(id, Tag.DEFAULT, x, y, true);
    }
    public static Entity createEntity(int id, double x, double y, boolean isRigid) {
        return createEntity(id, Tag.DEFAULT, x, y, isRigid);
    }
    public static Entity createEntity(int id, Tag tag, double x, double y) {
        return createEntity(id, tag, x, y, true);
    }
    public static Entity createEntity(int id, Tag tag, double x, double y, boolean isRigid) {
        Entity entity = new Entity(id, tag);
        addComponents(entity, x, y);
        return entity;
    }
}
