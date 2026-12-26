package com.demo.fusion.strategy;

import static org.assertj.core.api.Assertions.assertThat;

import com.demo.fusion.model.dto.CharacterData;
import java.util.Map;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class PromptStrategyContextTests {

    private final PromptStrategyContext context = new PromptStrategyContext(Map.of(
            "balanced", new BalancedPromptStrategy(),
            "humor", new HumorPromptStrategy(),
            "power", new PowerFocusStrategy()));

    @ParameterizedTest
    @CsvSource({"balanced, high-quality", "humor, humorous", "power, immense power", "unknown, high-quality"})
    void buildsThePromptOfTheChosenStrategy(String strategy, String expected) {
        String prompt = context.executeStrategy(strategy, new CharacterData("Hulk", "his strength"), null);

        assertThat(prompt).contains(expected, "Hulk", "his strength");
    }
}
