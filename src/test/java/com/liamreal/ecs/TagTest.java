package com.liamreal.ecs;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class TagTest {
    @Test
    public void Tag_name() {
        assertEquals("default", Tag.DEFAULT.name);
    }


    @Test
    public void Tag_stringToTag_returnsTag_whenExact() {
        Tag thing = Tag.stringToTag("DEFAULT");
        assertEquals(Tag.DEFAULT, thing);
    }
    @Test
    public void Tag_stringToTag_returnsTag_whenLowercase() {
        Tag thing = Tag.stringToTag("default");
        assertEquals(Tag.DEFAULT, thing);
    }

    
}