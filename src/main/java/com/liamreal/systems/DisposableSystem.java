package com.liamreal.systems;

import java.util.Iterator;
import java.util.Map;
import com.liamreal.components.cleanup.Disposable;
import com.liamreal.ecs.Entity;
import com.liamreal.ecs.EntityManager;

public class DisposableSystem {
    // removes all entities marked as disposable
    public void dispose(EntityManager entityManager) {
        Map<Integer, Entity> entityMap = entityManager.getEntityMap();
        Iterator<Entity> entities = entityMap.values().iterator();
        // using an iterator because modifying collection as we go
        while(entities.hasNext()) {
            Entity entity = entities.next();
            if (!entity.has(Disposable.class)) { continue; }
            entities.remove(); // remove from ITERATOR (removes from map)
        }
    }
}
