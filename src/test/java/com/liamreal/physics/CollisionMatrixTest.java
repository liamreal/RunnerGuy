package com.liamreal.physics;

import static org.junit.jupiter.api.Assertions.*;

import java.nio.file.Path;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Set;
import org.junit.jupiter.api.Test;
import com.liamreal.ecs.Tag;

public class CollisionMatrixTest {


    private static Path createTempFile(String json) throws IOException {
        Path tempFile = Files.createTempFile("collision_matrix_temp", ".json");
        Files.writeString(tempFile, json);
        return tempFile;
    }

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


    // will fail since default logic not yet implemented -- default should collide with everyone
    @Test
    void isCollide_returnsTrue_forDefaultCollisionNotInFile() throws IOException {
        // construct collision matrix from json file
        CollisionMatrix collisionMatrix = new CollisionMatrix(createTempFile("[]"));

        assertTrue(collisionMatrix.isCollide(new CollisionFilter(Tag.DEFAULT, Tag.ENEMY)));
    }
    
    @Test
    void isCollide_returnsTrue_forCollisionFilterFromFile() throws IOException {
        String sampleJson = "[\"player-enemy\"]";
        
        // construct collision matrix from json file
        CollisionMatrix collisionMatrix = new CollisionMatrix(createTempFile(sampleJson));

        assertTrue(collisionMatrix.isCollide(new CollisionFilter(Tag.PLAYER, Tag.ENEMY)));
    }

    @Test
    void isCollide_returnsFalse_forCollisionFilterNotInFile() throws IOException {
        String sampleJson = "[\"player-enemy\"]";
        
        // construct collision matrix from json file
        CollisionMatrix collisionMatrix = new CollisionMatrix(createTempFile(sampleJson));

        assertFalse(collisionMatrix.isCollide(new CollisionFilter(Tag.PLAYER, Tag.ITEM)));
    }

}