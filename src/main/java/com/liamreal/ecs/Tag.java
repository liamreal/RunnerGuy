package com.liamreal.ecs;

public enum Tag {
    // as seen in collsion_matrix.json
    DEFAULT("default"),
    PLAYER("player"),
    ENEMY("enemy"),
    ITEM("item");

    public final String name;

    private Tag(String name) {
        this.name = name;
    }
    // // as seen in collsion_matrix.json
    // DEFAULT,
    // PLAYER,
    // ENEMY,
    // ITEM;

    // // something like this -- may required a record
    // public Tag stringToTag(String tagString) {
    //     switch (tagString) {
    //         case DEFAULT.name():
    //             return Tag.DEFAULT;
    //         default:
    //             break;
    //     }
    // }

}
