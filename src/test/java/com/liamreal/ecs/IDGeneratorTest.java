package com.liamreal.ecs;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class IDGeneratorTest {
    @Test
    void next_returnsIncrementedId() {
        int id = IDGenerator.next();

        // id+1 == next()
        assertEquals(++id, IDGenerator.next());
    }
}
