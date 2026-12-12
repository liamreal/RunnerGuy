package com.liamreal.physics;

import java.io.File;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import javax.management.RuntimeErrorException;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.type.TypeReference;

public class CollisionMatrix {
    // holds all our possible collision combinations
	private Set<CollisionFilter> validCollisions;
    private String filePath = "config/collision/collision_matrix.json";

    public CollisionMatrix(Set<CollisionFilter> validCollisions) 
    {
        this.validCollisions = validCollisions;
    }

    // need to figure out how to do constructor overload but with file path
    public CollisionMatrix(String filePath) {
        // this.filePath = filePath; // update file path

        // List<String> collisionMatrixJson;
        // try
        // {
        //     collisionMatrixJson = (new ObjectMapper()).readValue(
        //         new File(this.filePath),
        //         new TypeReference<List<String>>() {}
        //     );
        // } catch (Exception e) {
        //     throw new RuntimeException(String.format("%\ns failed to read", filePath););
        // }
        
        // Set<CollisionFilter> validCollisions = new HashSet<>();
        // // // add each part to set as enums
        // // for (String s : collisionMatrixJson) {
        // //     String[] parts = string.split("-");
        // //     String part1 = parts[0]; // 004
        // //     String part2 = parts[1]; // 034556
        // // }

        // this(validCollisions);
    }

    // consider this to live in CollisionSystem and read json configuration for CollisionFilter pairs to add to set
    public boolean isCollide(CollisionFilter collisionFilter)
    {
        if (validCollisions.contains(collisionFilter)) { return true; }
        return false;
    }
}
