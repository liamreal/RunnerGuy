package com.liamreal.physics;

import java.io.File;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import com.liamreal.ecs.Tag;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.type.TypeReference;

public class CollisionMatrix {
    // holds all our possible collision combinations
	private Set<CollisionFilter> validCollisions;
    private String filePath;
    public static final String DEFAULT_FILE_PATH = "config/collision/collision_matrix.json";

    public CollisionMatrix(Set<CollisionFilter> validCollisions) 
    {
        this.validCollisions = validCollisions;
    }

    public CollisionMatrix(Path path) {
        this(path.toString());
    }

    // consider delegating set assignment at end using flexible bodies once java upgraded
    public CollisionMatrix(String filePath) {
        this.filePath = filePath; // update file path

        List<String> collisionMatrixJson;
        try
        {
            collisionMatrixJson = (new ObjectMapper()).readValue(
                new File(this.filePath),
                new TypeReference<List<String>>() {}
            );
        } catch (Exception e) {
            throw new RuntimeException(String.format("%\ns failed to read", filePath));
        }
        
        Set<CollisionFilter> validCollisions = new HashSet<>();

        // add each part to set as enums
        for (String collisionString : collisionMatrixJson) {
            try {
                String[] parts = collisionString.split("-");
                // get tags from string in json array
                Tag thisTag = Tag.stringToTag(parts[0]);
                Tag thatTag = Tag.stringToTag(parts[1]);
                // add this as a collision filter, if fails notify and skip
                validCollisions.add(new CollisionFilter(thisTag, thatTag));
            } catch(IllegalArgumentException ex) {
                System.err.println(String.format("\n%s collision in file %s was not a valid tag pair so was skipped! ensure both tags exist", collisionString, this.filePath));
            } catch(Exception ex) {
                System.err.println(String.format("\n%s collision in file %s was malformed so was skipped! ensure is in format \"tag1-tag2\"", collisionString, this.filePath));
            }
        }

        // add all DEFAULT collisions (since should collide with everything)
        for (Tag tag : Tag.values()) {
            validCollisions.add(new CollisionFilter(Tag.DEFAULT, tag));
        }

        // once java version upgraded, will be able to delegate this to set constructor using flexible bodies
        this.validCollisions = validCollisions;
    }

    // consider this to live in CollisionSystem and read json configuration for CollisionFilter pairs to add to set
    public boolean isCollide(CollisionFilter collisionFilter)
    {
        if (validCollisions.contains(collisionFilter)) { return true; }
        return false;
    }
}
