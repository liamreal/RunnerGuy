package com.liamreal.physics;

import java.util.Set;

public class CollisionMatrix {
    // holds all our possible collision combinations
	private Set<CollisionFilter> validCollisions;

    public CollisionMatrix(Set<CollisionFilter> validCollisions) 
    {
        this.validCollisions = validCollisions;
    }

    // consider this to live in CollisionSystem and read json configuration for CollisionFilter pairs to add to set
    public boolean isCollide(CollisionFilter collisionFilter)
    {
        System.out.println("---------------------------------");
        System.out.println("---------------------------------");
        System.out.println(collisionFilter);
        System.out.println(collisionFilter.hashCode());
        System.out.println(validCollisions);
        System.out.println(validCollisions.hashCode());
        System.out.println("---------------------------------");
        System.out.println("---------------------------------");
        if (validCollisions.contains(collisionFilter)) { return true; }
        return false;
    }
}
