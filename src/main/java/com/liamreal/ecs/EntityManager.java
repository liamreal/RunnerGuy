package com.liamreal.ecs;

import java.util.HashMap;
import java.util.Map;

public class EntityManager {
    // allows easy access and removal when entities found
    private Map<Integer, Entity> entityMap = new HashMap<>();

    public Entity createEntity(Tag tag) {
        Entity entity = new Entity(IDGenerator.next(), tag);
        entityMap.put(entity.getId(), entity);
        return entity;
    }

    public Entity createEntity() {
        return createEntity(Tag.DEFAULT);
    }

    // if want to add already created entity, if same id exists return false
    public Entity tryAddEntity(Entity entity) {
        Entity existingEntity = entityMap.putIfAbsent(entity.getId(), entity);
        if (existingEntity != null) { System.err.println(String.format("EntityManager failed to add new entity with id %d, entity with same id already exists in map and has been returned by method! Dispose of it or use a unique id using IDGenerator to add new entities!!!", existingEntity.getId())); }
        return existingEntity;
    }

    public Map<Integer,Entity> getEntityMap() {
        return this.entityMap;
    }

    // getter for particular entity
    public Entity getEntity(Integer entityId) {
        return this.getEntityMap().get(entityId);
    }

    // if no entity with this id returns null
    public Entity removeEntity(Integer entityId) {
        return this.getEntityMap().remove(entityId);
    }

    // get number of entities
    public int getEntityCount() {
        return entityMap.size();
    }
}