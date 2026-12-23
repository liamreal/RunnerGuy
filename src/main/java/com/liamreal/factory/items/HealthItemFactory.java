package com.liamreal.factory.items;

import com.liamreal.user.Config;
import com.liamreal.util.Vector2f;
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
import com.liamreal.items.HealthItem;
import com.liamreal.physics.shapes.Circle;

public class HealthItemFactory {
    private static Config config = Config.getInstance();
    public static Entity createHealth(EntityManager entityManager, TextureManager textureManager) {
        return HealthItemFactory.createHealth(entityManager, textureManager, 1);
    }

    public static Entity createHealth(EntityManager entityManager, TextureManager textureManager, int healing) {    
        Entity consumableHealth = entityManager.createEntity(Tag.ITEM);
        // add to centre but slightly left
        consumableHealth.add(new Transform(GameDisplay.getDisplayCentre().MinusVector(new Vector2f(100, 0))));
        consumableHealth.add(new Velocity(config.getGeneralMoveSpeed()));
        consumableHealth.add(new SpriteRenderer(new SpriteSheet(
                textureManager.getAsset("health.png"),
                GameDisplay.getSpriteWidth(), 
                GameDisplay.getSpriteHeight()
            ),
            false
        ));

        // collider for collision checking
        consumableHealth.add(new Collider(new Circle(consumableHealth.get(Transform.class).getPosition(), HealthItemFactory.calculateColliderLength())));
        
        consumableHealth.add(new Consumable(new HealthItem(healing)));
        return consumableHealth;
    }

    private static int calculateColliderLength() {
        return Math.max((int) (GameDisplay.getSpriteWidth()/2.0 * 0.9), 1);
    }
}
