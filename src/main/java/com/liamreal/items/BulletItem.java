package com.liamreal.items;

import com.liamreal.components.physics.Collider;
import com.liamreal.components.physics.Transform;
import com.liamreal.components.user.Controllable;
import com.liamreal.ecs.Entity;
import com.liamreal.ecs.EntityManager;

public class BulletItem implements Item {
    private boolean isFlagged = false;
    private int damage;

    public BulletItem(int damage) {
        this.damage = damage;
    }

    public boolean isFlagged() {
        return isFlagged;
    }
    
    public void use(EntityManager em, Entity e) {
        if (isFlagged()) { return; }
        // if not using, dont activate
        Controllable controllable = e.get(Controllable.class);
        if (!controllable.getActiveControls().contains("use")) { return; }

        // now can move onto getting position to spawn bullet entity

        // get transform, collider, so can spawn in middle of player but ahead
        Transform transform = e.get(Transform.class);
        Collider collider = e.get(Collider.class);

        // creating bullet entity

            // this gets a bit tricky because you somehow need to add the bullet entity to the Model's EntityManager 
            // because it will need to be passed into that manager in order to be seen by all the various systems 
            // that are running on that entity manager, and if i do that, where does it end? what else am i to 
            // inject into the use method? i will end up having to refactor it every time a new item needs something 
            // new, 

        // use a factory to create a bullet entity with a given damage


        isFlagged = true;
    }
}
