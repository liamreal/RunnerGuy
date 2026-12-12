package com.liamreal.physics;

import java.util.Set;

public class CollisionMatrix {
    // holds all our possible collision combinations
	private Set<CollisionFilter> validCollisions;
    private String filePath = "config/collision/collision_matrix.json";

    public CollisionMatrix(Set<CollisionFilter> validCollisions) 
    {
        this.validCollisions = validCollisions;
    }

    public CollisionMatrix(String filePath) {
        // read file path passed in, otherwise fallback to default
    }

    // consider this to live in CollisionSystem and read json configuration for CollisionFilter pairs to add to set
    public boolean isCollide(CollisionFilter collisionFilter)
    {
        if (validCollisions.contains(collisionFilter)) { return true; }
        return false;
    }
}
