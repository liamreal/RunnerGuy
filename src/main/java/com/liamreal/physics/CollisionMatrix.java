package com.liamreal.physics;

import java.util.Set;

public class CollisionMatrix {
	private Set<CollisionFilter> validCollisions;

    // consider singleton for this that lives in the CollisionSystem and reads json configuration for CollisionFilter pairs to add to set

    public boolean isCollide(CollisionFilter collisionFilter)
    {
        if (validCollisions.contains(collisionFilter)) { return true; }
        return false;
    }
}
