package com.demo.fusion.util;

import org.springframework.stereotype.Component;

import java.util.concurrent.atomic.AtomicLong;

/**
 * Simple thread-safe generator of transaction IDs for demonstration. IDs restart with the application,
 * like the in-memory database that stores them.
 */
@Component
public class FusionIdGenerator {

    private final AtomicLong counter = new AtomicLong(1);

    public long generateId() {
        return counter.getAndIncrement();
    }
}
