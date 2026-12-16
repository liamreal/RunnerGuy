package com.liamreal.ecs;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class TagTest {
    @Test
    public void testTagName() {
        assertEquals("default", Tag.DEFAULT.name);
    }

    
}