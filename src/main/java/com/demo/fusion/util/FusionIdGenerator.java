package com.demo.fusion.util;

import java.util.concurrent.atomic.AtomicLong;

/**
 * Simple thread-safe singleton utility that generates unique IDs for demonstration.
 */
public class FusionIdGenerator {

    private static final FusionIdGenerator INSTANCE = new FusionIdGenerator();
    private final AtomicLong counter = new AtomicLong(1);

    private FusionIdGenerator() {}

    public static FusionIdGenerator getInstance() {
        return INSTANCE;
    }

    public long generateId() {
        return counter.getAndIncrement();
    }
}
