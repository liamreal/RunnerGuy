package com.liamreal.systems;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import com.liamreal.components.physics.Collider;
import com.liamreal.ecs.Entity;
import com.liamreal.physics.Collision;
import com.liamreal.physics.CollisionFilter;
import com.liamreal.physics.CollisionMatrix;

public class CollisionSystem {
	// will hold current entities colliding in system
	private Set<Collision> currentCollisions;
	// for checking entities colliding based on tags
	private CollisionMatrix collisionMatrix;

	// upon creation no collisions
	public CollisionSystem(CollisionMatrix collisionMatrix) {
		this.currentCollisions = new HashSet<>();
		this.collisionMatrix = collisionMatrix;
	}


	// clear current collisions
	public void clearCurrentCollisions() { this.currentCollisions.clear(); }

	// getters for current collisions
	public Set<Collision> getCurrentCollisions() { return this.currentCollisions; }
	public List<Collision> getCurrentCollisionsAsList() { return new ArrayList<>(this.getCurrentCollisions()); }

	// add a collision to current collisions
	private void addCurrentCollision(Collision collision) { this.currentCollisions.add(collision); }

    // collision between two entities
    private void collide(Entity thisEntity, Entity otherEntity) {
		// early return if tags dont collide
		if (!collisionMatrix.isCollide(new CollisionFilter(thisEntity, otherEntity))) { return; }
		// otherwise get all collision details
        Collision collision = new Collision(thisEntity, otherEntity);
		// add to collisions if positive (otherwise dont as they didnt collide)
        if (collision.check()){ this.addCurrentCollision(collision); }
    }

    // check if any collisions with all other objects, if so, check collisions between them
	public void checkCollisions(List<Entity> entities, int entityIndex) {
		Entity thisEntity = entities.get(entityIndex);
		// no collider
		if (!thisEntity.has(Collider.class)) { return; }
		// look at others can collide with
		for (int j = entityIndex + 1; j < entities.size(); j++) {
			Entity otherEntity = entities.get(j);
			// if same entity skip
			if (thisEntity.equals(otherEntity)) { continue; }
			// other no collider
			if (!otherEntity.has(Collider.class)) { continue; }

			// adjust both entity directions
			this.collide(thisEntity, otherEntity);
		}
	}



}
