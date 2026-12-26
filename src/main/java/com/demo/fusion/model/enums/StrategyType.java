package com.demo.fusion.model.enums;

import com.fasterxml.jackson.annotation.JsonCreator;

public enum StrategyType {
    BALANCED,
    POWER,
    HUMOR;

    @JsonCreator
    public static StrategyType fromString(String value) {
        if (value == null) return BALANCED;
        try {
            return StrategyType.valueOf(value.trim().toUpperCase());
        } catch (IllegalArgumentException ex) {
            return BALANCED; // fallback for invalid inputs
        }
    }
}
