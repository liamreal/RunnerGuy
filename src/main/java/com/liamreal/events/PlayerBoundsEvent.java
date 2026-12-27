package com.liamreal.events;

import com.liamreal.components.graphics.SpriteRenderer;
import com.liamreal.components.physics.Transform;
import com.liamreal.components.user.Controllable;
import com.liamreal.ecs.Entity;
import com.liamreal.ecs.EntityManager;
import com.liamreal.ecs.Tag;
import com.liamreal.util.Vector2f;

public class PlayerBoundsEvent extends AbstractEvent {
    Vector2f topLeftCorner;
    Vector2f bottomRightCorner;
    public PlayerBoundsEvent(Vector2f topLeftCorner, Vector2f bottomRightCorner) {
        this.topLeftCorner = topLeftCorner;
        this.bottomRightCorner = bottomRightCorner;
    }
    public void run(EntityManager entityManager) {
        for (Entity entity : entityManager.getEntityMap().values()) {
            if (!isPlayer(entity)) { continue; }
            keepInBounds(entity);
        }
    }
    
    private boolean isPlayer(Entity entity) {
        // dont do for not players
        if (!entity.has(Controllable.class) && entity.getTag() != Tag.PLAYER) { return false; }
        return true;
    }
    private void keepInBounds(Entity entity) {
        Transform transform = entity.get(Transform.class);
        SpriteRenderer spriteRenderer = entity.get(SpriteRenderer.class);
        int spriteWidth, spriteHeight;
        if (transform == null) { return; }
        // 0 if no sprite size
        if (spriteRenderer == null) { spriteWidth = spriteHeight = 0; }
        else {
            spriteWidth = spriteRenderer.getSpriteWidth();
            spriteHeight = spriteRenderer.getSpriteHeight();
        }
        Vector2f position = transform.getPosition();
        // case out of bounds down
        if (position.getY() >= bottomRightCorner.getY() - spriteHeight) {
            position.setY(bottomRightCorner.getY() - spriteHeight);
        }
        // case out of bounds up
        if (position.getY() <= topLeftCorner.getY()) {
            position.setY(topLeftCorner.getY());
        }
        // case out of bounds right
        if (position.getX() >= bottomRightCorner.getX() - spriteWidth) {
            position.setX(bottomRightCorner.getX() - spriteWidth);
        }
        // case out of bounds left
        if (position.getX() <= topLeftCorner.getX()) {
            position.setX(topLeftCorner.getX());
        }
    }
}
