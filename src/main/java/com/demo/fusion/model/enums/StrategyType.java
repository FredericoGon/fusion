package com.demo.fusion.model.enums;

public enum StrategyType {
    BALANCED,
    POWER,
    HUMOR;

    public static StrategyType fromString(String value) {
        if (value == null) return BALANCED;
        try {
            return StrategyType.valueOf(value.trim().toUpperCase());
        } catch (IllegalArgumentException ex) {
            return BALANCED; // fallback for invalid inputs
        }
    }
}
