package com.liamreal.ecs;

import java.util.concurrent.atomic.AtomicInteger;

// thread-safe id generator
public final class IDGenerator {
    private static final AtomicInteger nextId = new AtomicInteger(0);

    private IDGenerator() {}

    public static int next() {
        return nextId.getAndIncrement();
    }
}