package com.demo.fusion.strategy;

import com.demo.fusion.model.dto.CharacterData;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
@RequiredArgsConstructor
public class PromptStrategyContext {

    private final Map<String, PromptStrategy> strategies;

    public String executeStrategy(String type, CharacterData marvel, CharacterData pokemon) {
        PromptStrategy strategy = strategies.getOrDefault(type, strategies.get("balanced"));
        return strategy.createPrompt(marvel, pokemon);
    }
}
