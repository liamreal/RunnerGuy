package com.liamreal.components.physics;

import com.liamreal.ecs.Component;
import com.liamreal.physics.shapes.Circle;
import com.liamreal.util.Vector2f;

public class Collider implements Component {
    private Circle shape;
    private boolean isRigid;

    public Collider(Circle shape) {
        this(shape, true);
    }

    public Collider(Circle shape, boolean isRigid) {
        this.shape = shape;
        this.isRigid = isRigid;
    }

    public boolean isRigid() {
        return isRigid;
    }

    public void setPosition(Vector2f newPosition) {
        this.shape.setCentre(newPosition);
    }
    public double getLength() { return this.shape.getRadius(); }
    public Vector2f getPosition() { return this.shape.getCentre(); }
}
