package com.liamreal.factory;

import com.liamreal.assets.TextureManager;
import com.liamreal.components.combat.Damage;
import com.liamreal.components.combat.Health;
import com.liamreal.components.graphics.SpriteRenderer;
import com.liamreal.components.physics.Collider;
import com.liamreal.components.physics.Transform;
import com.liamreal.components.physics.Velocity;
import com.liamreal.display.GameDisplay;
import com.liamreal.ecs.Entity;
import com.liamreal.ecs.IDGenerator;
import com.liamreal.ecs.Tag;
import com.liamreal.graphics.SpriteSheet;
import com.liamreal.physics.shapes.Circle;
import com.liamreal.user.Config;
import com.liamreal.util.Vector2f;

public class BulletFactory {
    private static Config config = Config.getInstance();
    public static Entity createBullet(TextureManager textureManager, int damage) {    
        Entity bullet = new Entity(IDGenerator.next(), Tag.BULLET);
        bullet.add(new Transform(new Vector2f()));
        Velocity velocity = new Velocity(config.getBulletMoveSpeed());
        bullet.add(velocity);
        velocity.setDirection(new Vector2f(0, -1));
        bullet.add(new SpriteRenderer(new SpriteSheet(
                textureManager.getAsset("bullet.png"),
                GameDisplay.getSpriteWidth(), 
                GameDisplay.getSpriteHeight()
            ),
            false
        ));
        bullet.add(new Collider(new Circle(bullet.get(Transform.class).getPosition(), BulletFactory.calculateEnemyColliderLength())));
        
        // combat components
        bullet.add(new Health(1));
        bullet.add(new Damage(1));

        
        return bullet;
    }

    private static int calculateEnemyColliderLength() {
        // make collider 90% of half of sprite width, if less than 1 it will make collider at least 1 (making it positive)
        return Math.max((int) (GameDisplay.getSpriteWidth()/2.0 * 0.9), 1);
    }
}