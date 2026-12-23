package com.liamreal.ecs;

import java.util.Arrays;

public enum Tag {
    // string name in constructor args as seen in collision_matrix.json
    DEFAULT("default"),
    PLAYER("player"),
    ENEMY("enemy"),
    ITEM("item"),
    BULLET("bullet"),
    THING("thing");

    public final String name;

    private Tag(String name) {
        this.name = name;
    }

    // returns ["default", "player", ...]
    public static String[] names() {
        return Arrays.stream(Tag.values()).map(tag -> tag.name).toArray(String[]::new);
    }

    // convert string to existing tag, otherwise exception
    public static Tag stringToTag(String tagString) {
        try {
            // case-insensitive so "default" => "DEFAULT" (same as Tag.values())
            return Tag.valueOf(tagString.toUpperCase());
        } catch (IllegalArgumentException ex) {
            throw new RuntimeException(String.format("%s is not a valid Tag, valid tags include: %s", tagString, Arrays.toString(Tag.names())));
        }
    }

}
