package com.demo.fusion.model.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Represents a message received from Kafka to trigger a Marvel→Pokémon fusion process.
 */
public record FusionResultDto(
        @NotNull(message = "Id must be provided")
        UUID id,
        @Size(max = 100, message = "Status must be at most 100 characters")
        String status,
        LocalDateTime createdAt
) {}
