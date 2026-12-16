package com.liamreal.physics;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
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

    @Override
    public String toString() {
        return String.format("CollisionFilter(%s,%s)", thisTag.name(), otherTag.name()); 
    }

    // for hash sets, CollisionFilter(Tag.DEFAULT, Tag.PLAYER) == CollisionFilter(Tag.PLAYER, Tag.DEFAULT)
    @Override
    public int hashCode() {
        int thisTagOrdinal = thisTag.ordinal(); 
        int otherTagOrdinal = otherTag.ordinal(); 
        // sorted list based on ordinal of tag enum as hash
        return Objects.hash(Math.min(thisTagOrdinal, otherTagOrdinal), Math.max(thisTagOrdinal, otherTagOrdinal));
    }
    
    @Override
    public boolean equals(Object obj) {
        if (obj == null) { return false; }
        if (obj.getClass() != this.getClass()) { return false; }
        CollisionFilter other = (CollisionFilter) obj;
        // list for enums ordinals       
        List<Integer> thisCollisionFilter = new ArrayList<>(List.of(this.thisTag.ordinal(), this.otherTag.ordinal()));
        List<Integer> otherCollisionFilter = new ArrayList<>(List.of(other.thisTag.ordinal(), other.otherTag.ordinal()));
        // both same hashcode
        return thisCollisionFilter.equals(otherCollisionFilter);
    }

}
