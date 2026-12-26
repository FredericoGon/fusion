package com.demo.fusion.config;

import static org.assertj.core.api.Assertions.assertThat;

import com.demo.fusion.model.dto.FusionMessage;
import com.demo.fusion.model.enums.StrategyType;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.core.io.ClassPathResource;

class FusionMessageReadingTests {

    @Test
    void readsTheExampleRequest() throws IOException {
        byte[] example = new ClassPathResource("templates/requestExample.json").getContentAsByteArray();

        assertThat(read(example)).isEqualTo(new FusionMessage("Iron Man", StrategyType.POWER));
    }

    @ParameterizedTest
    @CsvSource({"HUMOR, HUMOR", "humor, HUMOR", "unknown, BALANCED"})
    void readsAStrategyInAnyCaseAndFallsBackToBalanced(String sent, StrategyType expected) {
        String json = "{\"marvelCharacter\": \"Hulk\", \"strategy\": \"%s\"}".formatted(sent);

        assertThat(read(json.getBytes(StandardCharsets.UTF_8)).strategy()).isEqualTo(expected);
    }

    /** Reads with the deserializer the Kafka listener is configured with. */
    private static FusionMessage read(byte[] json) {
        var consumers = new KafkaConsumerConfig().kafkaListenerContainerFactory().getConsumerFactory();
        return (FusionMessage) consumers.getValueDeserializer().deserialize(KafkaTopics.FUSION_REQUESTS, json);
    }
}
