package com.demo.fusion.strategy;

import com.demo.fusion.model.dto.CharacterData;
import com.demo.fusion.util.PromptBuilder;
import org.springframework.stereotype.Component;

@Component("balanced")
public class BalancedPromptStrategy implements PromptStrategy {

    @Override
    public String createPrompt(CharacterData marvel, CharacterData ignored) {
        return new PromptBuilder()
                .withBase("Create a high-quality image of a Marvel character reimagined as a Pokémon.")
                .addDescription(marvel.name() + " is known for " + marvel.description() + ".")
                .addStyle("Preserve the essence of the character while transforming it into Pokémon style, colorful and detailed.")
                .build();
    }
}
