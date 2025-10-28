package com.demo.fusion.config.consumer;

import com.demo.fusion.config.KafkaTopics;
import com.demo.fusion.model.dto.FusionMessage;
import com.demo.fusion.service.FusionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import org.springframework.validation.annotation.Validated;

/**
 * Kafka listener for fusion requests.
 */
@Slf4j
@Component
@Validated
@RequiredArgsConstructor
public class FusionKafkaListener {

    private final FusionService fusionService;

    @KafkaListener(
            topics = KafkaTopics.FUSION_REQUESTS,
            groupId = "fusion-consumer-group",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void onMessage(@Valid FusionMessage message) {
        log.info("Received fusion request: {} + {}", message.marvelCharacter(), message.strategy());
        try {
            fusionService.processFusion(message);
            log.info("Fusion processed successfully for {} + {}", message.marvelCharacter(), message.strategy());
        } catch (Exception ex) {
            log.error("Failed to process fusion message: {}", message, ex);
        }
    }
}
