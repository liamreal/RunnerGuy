package com.liamreal.factory.items;

import com.liamreal.assets.TextureManager;
import com.liamreal.components.graphics.SpriteRenderer;
import com.liamreal.components.items.Consumable;
import com.liamreal.components.physics.Collider;
import com.liamreal.components.physics.Transform;
import com.liamreal.components.physics.Velocity;
import com.liamreal.display.GameDisplay;
import com.liamreal.ecs.Entity;
import com.liamreal.ecs.EntityManager;
import com.liamreal.ecs.Tag;
import com.liamreal.graphics.SpriteSheet;
import com.liamreal.items.BulletItem;
import com.liamreal.physics.shapes.Circle;
import com.liamreal.user.Config;
import com.liamreal.util.Vector2f;

public class BulletItemFactory {
    private static Config config = Config.getInstance();

    public static Entity createBullet(EntityManager entityManager, TextureManager textureManager) {
        return BulletItemFactory.createBullet(entityManager, textureManager, 1);
    }  

    public static Entity createBullet(EntityManager entityManager, TextureManager textureManager, int damage) {    
        Entity bullet = entityManager.createEntity(Tag.BULLET);
        // add to centre but slightly right
        bullet.add(new Transform(GameDisplay.getDisplayCentre().PlusVector(new Vector2f(100, 0))));
        bullet.add(new Velocity(config.getGeneralMoveSpeed()));
        bullet.add(new SpriteRenderer(new SpriteSheet(
                textureManager.getAsset("bullet.png"),
                GameDisplay.getSpriteWidth(), 
                GameDisplay.getSpriteHeight()
            ),
            false
        ));

        // collider for collision checking
        bullet.add(new Collider(new Circle(bullet.get(Transform.class).getPosition(), BulletItemFactory.calculateColliderLength())));
        
        bullet.add(new Consumable(new BulletItem(damage)));
        return bullet;
    }

    private static int calculateColliderLength() {
        return Math.max((int) (GameDisplay.getSpriteWidth()/2.0 * 0.9), 1);
    }
}
