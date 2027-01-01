package com.liamreal.items;

import java.util.concurrent.TimeUnit;

import com.liamreal.components.graphics.SpriteRenderer;
import com.liamreal.components.physics.Transform;
import com.liamreal.components.user.Controllable;
import com.liamreal.ecs.Entity;
import com.liamreal.events.Event;
import com.liamreal.events.SpawnEvent;
import com.liamreal.factory.BulletFactory;
import com.liamreal.game.GameLoop;
import com.liamreal.models.ArcadeModel;
import com.liamreal.time.SystemTimeProvider;
import com.liamreal.time.TimeProvider;

public class BulletItem extends AbstractItem {
    private int damage;
    private TimeProvider timeProvider;
    public static final long SPAWN_COOLDOWN_MILLISECONDS = 1000;
    public static final long ITEM_LIFETIME_MILLISECONDS = 5000; // length of time item exists in inventory for
    private final long startLifetimeNanos;
    private long lastSpawnTimeNanos;

    public BulletItem(int damage, TimeProvider timeProvider) {
        this.damage = damage;
        this.timeProvider = timeProvider;
        this.startLifetimeNanos = timeProvider.nanoTime();
        this.lastSpawnTimeNanos = this.startLifetimeNanos - SPAWN_COOLDOWN_MILLISECONDS;
    }
    public BulletItem(int damage) { this(damage, new SystemTimeProvider()); }
    
    private long getLifetimeMilliseconds() {
        return TimeUnit.NANOSECONDS.toMillis(timeProvider.nanoTime() - this.startLifetimeNanos);
    }
    private long getTimeSinceLastSpawnMilliseconds() {
        return TimeUnit.NANOSECONDS.toMillis(timeProvider.nanoTime() - this.lastSpawnTimeNanos);
    }
    private void updateLastSpawnTime() { this.lastSpawnTimeNanos = this.timeProvider.nanoTime(); }
    
    public void use(Entity e) {
        if (isFlagged()) { return; }
        if (getLifetimeMilliseconds() >= ITEM_LIFETIME_MILLISECONDS) { setFlagged(); }
        if (getTimeSinceLastSpawnMilliseconds() < SPAWN_COOLDOWN_MILLISECONDS) { return; }
        // if not using, dont activate
        Controllable controllable = e.get(Controllable.class);
        // cannot fire if no controls
        if (controllable == null) { return; }
        if (!controllable.getActiveControls().contains("use")) { return; }

        // get player transform and sprite so can spawn relative to it
        Transform transform = e.get(Transform.class);
        SpriteRenderer spriteRenderer = e.get(SpriteRenderer.class);
        if (transform == null || spriteRenderer == null) { return; }
        
        // use a factory to create a bullet entity with given damage
        Entity bullet = BulletFactory.createBullet(GameLoop.textureManager, damage);

        // get transform and sprite for determining spawn position
        Transform bulletTransform = bullet.get(Transform.class);
        SpriteRenderer bulletSpriteRenderer = bullet.get(SpriteRenderer.class);
        if (bulletTransform == null || bulletSpriteRenderer == null) { return; }

        // spawns bullet horizontall in middle of player but half of it sticking out vertically
        bulletTransform.getPosition().setX(transform.getPosition().getX() + (spriteRenderer.getSpriteWidth()/2) - (bulletSpriteRenderer.getSpriteWidth()/2));
        bulletTransform.getPosition().setY(transform.getPosition().getY() - (bulletSpriteRenderer.getSpriteHeight()/2));
        
        // add spawn event for bullet
        Event event = new SpawnEvent(bullet);
        ArcadeModel.eventSystem.add(event);

        // reset last spawn to now
        this.updateLastSpawnTime();
    }
}
