package com.liamreal.models;

import com.liamreal.display.GameDisplay;
import com.liamreal.ecs.Entity;
import com.liamreal.ecs.EntityManager;
import com.liamreal.events.OutOfBoundsEvent;
import com.liamreal.events.PlayerBoundsEvent;
import com.liamreal.physics.CollisionMatrix;
import com.liamreal.systems.MovementSystem;
import com.liamreal.util.Vector2f;
import com.liamreal.systems.CollisionSystem;
import com.liamreal.systems.InputSystem;
import com.liamreal.systems.InventorySystem;
import com.liamreal.systems.CombatSystem;
import com.liamreal.systems.ConsumableSystem;
import com.liamreal.systems.DisposableSystem;

import java.util.Collection;

public class ArcadeModel extends Model{ 
	private final MovementSystem movementSystem = new MovementSystem();
	private final CollisionSystem collisionSystem = new CollisionSystem(new CollisionMatrix(CollisionMatrix.DEFAULT_FILE_PATH));
	private final CombatSystem combatSystem = new CombatSystem();
	private final InputSystem inputSystem = new InputSystem();
	private final ConsumableSystem consumableSystem = new ConsumableSystem();
	private final InventorySystem inventorySystem = new InventorySystem();
	private final DisposableSystem disposableSystem = new DisposableSystem();
	
	public ArcadeModel() {
		super();
		// out of bounds event for camera size
		eventSystem.add(new OutOfBoundsEvent(new Vector2f(0, 0), new Vector2f(GameDisplay.getDisplayX(), GameDisplay.getDisplayY())));
		// player bounds to keep player in camera
		eventSystem.add(new PlayerBoundsEvent(new Vector2f(0, 0), new Vector2f(GameDisplay.getDisplayX(), GameDisplay.getDisplayY())));
	}
	
	// This is the heart of the game , where the model takes in all the inputs ,decides the outcomes and then changes the model accordingly. 
	public boolean update() 
	{
		eventSystem.run(entityManager);
		collisionSystem.clearCurrentCollisions(); // reset collisions every update
		inputSystem.update(this.getEntities()); // for controllable entities
		movementSystem.move(this.getEntities(), collisionSystem); // move w.r.t collisions (put null as collisionSystem arg to ignore collisions)
		combatSystem.update(collisionSystem.getCurrentCollisions());
		consumableSystem.consume(collisionSystem.getCurrentCollisions());
		inventorySystem.use(this.getEntities());
		// entity cleanup for those to be removed
		disposableSystem.dispose(entityManager);
		// some condition that returns true once a level completed

		//	otherwise return false (loop still going)
		return false;
	}

	public EntityManager getEntityManager() { return this.entityManager; }
	public EntityManager getBackgroundManager() { return this.backgroundManager; }
	public Collection<Entity> getEntities() { return this.entityManager.getEntityMap().values(); }
	public Collection<Entity> getBackground() { return this.backgroundManager.getEntityMap().values(); }
}