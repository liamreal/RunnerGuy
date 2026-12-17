package com.liamreal.ecs;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;

import org.junit.jupiter.api.Test;

public class TagTest {
    // name is lowercase string
    @Test
    public void Tag_name() {
        assertEquals("default", Tag.DEFAULT.name);
    }

    // testing string to tag conversion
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
    @Test
    public void Tag_stringToTag_throwsException_whenNoTagFound() {
        RuntimeException ex = assertThrows(
            RuntimeException.class,
            () -> Tag.stringToTag("doesntExistor")
        );
        assertTrue(ex.getMessage().contains("not a valid Tag"));

    }

    // verifying names are just lowercase version of tag enum value
    // (so this catches misspelled string names assigned to Tags)
    @Test
    public void Tag_names_returnsLowercaseTagNameArray() {
        // basically a different implementation that does the same thing
        String[] tagLowerCaseStrings = Arrays.stream(Tag.values()).map(tag -> tag.name().toLowerCase()).toArray(String[]::new);
        assertArrayEquals(tagLowerCaseStrings, Tag.names());
    }

    
}