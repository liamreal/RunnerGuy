package com.liamreal.events;

import com.liamreal.components.cleanup.Disposable;
import com.liamreal.components.graphics.SpriteRenderer;
import com.liamreal.components.physics.Transform;
import com.liamreal.ecs.Entity;
import com.liamreal.ecs.EntityManager;
import com.liamreal.util.Vector2f;

public class OutOfBoundsEvent extends AbstractEvent {
    Vector2f topLeftCorner;
    Vector2f bottomRightCorner;
    public OutOfBoundsEvent(Vector2f topLeftCorner, Vector2f bottomRightCorner) {
        this.topLeftCorner = topLeftCorner;
        this.bottomRightCorner = bottomRightCorner;
    }
    public void run(EntityManager entityManager) {
        for (Entity entity : entityManager.getEntityMap().values()) {
            if (!isOutOfBounds(entity)) { continue; }
            entity.add(new Disposable());
        }
    }
    private boolean isOutOfBounds(Entity entity) {
        Transform transform = entity.get(Transform.class);
        SpriteRenderer spriteRenderer = entity.get(SpriteRenderer.class);
        int spriteWidth, spriteHeight;
        if (transform == null) { return false; }
        // assume no sprite size if doesnt exist (so can still remove items outside without a sprite)
        if (spriteRenderer == null) { spriteWidth = spriteHeight = 0; }
        else {
            spriteWidth = spriteRenderer.getSpriteWidth();
            spriteHeight = spriteRenderer.getSpriteHeight();
        }
        Vector2f position = transform.getPosition();
        // case out of bounds down
        if (position.getY() >= bottomRightCorner.getY()) {
            return true;
        }
        // case out of bounds up
        if (position.getY() <= topLeftCorner.getY() - spriteHeight) {
            return true;
        }
        // case out of bounds right
        if (position.getX() >= bottomRightCorner.getX()) {
            return true;
        }
        // case out of bounds left
        if (position.getX() <= topLeftCorner.getX() - spriteWidth) {
            return true;
        }
        // otherwise not out of bounds
        return false;
    }
}
