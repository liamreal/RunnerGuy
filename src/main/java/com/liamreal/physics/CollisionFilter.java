package com.liamreal.physics;

import com.liamreal.ecs.Entity;
import com.liamreal.ecs.Tag;

public class CollisionFilter {
    private Tag thisTag;
    private Tag otherTag;

    // can initialise using 2 entities and get their tags, or 2 tags directly
    public CollisionFilter(Entity thisEntity, Entity otherEntity) {
        this(thisEntity.getTag(), otherEntity.getTag());
    }
    public CollisionFilter(Tag thisTag, Tag otherTag) {
        this.thisTag = thisTag;
        this.otherTag = otherTag;
    }

    // for hash sets, CollisionFilter(Tag.DEFAULT, Tag.PLAYER) == CollisionFilter(Tag.PLAYER, Tag.DEFAULT)
    @Override
    public int hashCode() {
        // order-independent hash, adding their integer indices (order) in the Tag enum list
        return Integer.hashCode(thisTag.ordinal()) + Integer.hashCode(otherTag.ordinal()); 
    }

}
