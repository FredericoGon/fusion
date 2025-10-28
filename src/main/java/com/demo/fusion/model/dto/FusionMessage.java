package com.demo.fusion.model.dto;

import com.demo.fusion.model.enums.StrategyType;
import jakarta.validation.constraints.NotBlank;

/**
 * Represents a message received from Kafka to trigger a Marvel→Pokémon fusion process.
 */
public record FusionMessage(
        @NotBlank(message = "Marvel character name cannot be blank")
        String marvelCharacter,
        StrategyType strategy
) {}
