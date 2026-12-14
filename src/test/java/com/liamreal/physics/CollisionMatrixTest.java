package com.liamreal.physics;

import static org.junit.jupiter.api.Assertions.*;

import java.nio.file.Path;
import java.nio.file.Files;
import java.util.Set;
import org.junit.jupiter.api.Test;
import com.liamreal.ecs.Tag;

public class CollisionMatrixTest {

    @Test
    void isCollide_returnsTrue_forCollisionFilterInSet() {
        Set<CollisionFilter> validCollisions = Set.of(new CollisionFilter(Tag.DEFAULT, Tag.DEFAULT));
        CollisionMatrix collisionMatrix = new CollisionMatrix(validCollisions);

        assertTrue(collisionMatrix.isCollide(new CollisionFilter(Tag.DEFAULT, Tag.DEFAULT)));
    }
    @Test
    void isCollide_returnsFalse_forMissingCollisionFilter() {
        Set<CollisionFilter> validCollisions = Set.of(new CollisionFilter(Tag.DEFAULT, Tag.DEFAULT));
        CollisionMatrix collisionMatrix = new CollisionMatrix(validCollisions);

        assertFalse(collisionMatrix.isCollide(new CollisionFilter(Tag.DEFAULT, Tag.PLAYER)));
    }

    @Test
    void isCollide_returnsTrue_forCollisionFilterFromFile() {
        String sampleJson = "[\"player\"-\"enemy\"]";
        // simulate collision matrix file
        Path tempFile = Files.createTempFile("collision_matrix_temp", ".json");
        Files.writeString(tempFile, sampleJson);
        Path collisionMatrixFile = Files.createTempFile("collision_matrix", ".json");
        
        // construct collision matrix from json file
        CollisionMatrix collisionMatrix = new CollisionMatrix(collisionMatrixFile);

        assertTrue(collisionMatrix.isCollide(new CollisionFilter(Tag.PLAYER, Tag.ENEMY)));
    }

}