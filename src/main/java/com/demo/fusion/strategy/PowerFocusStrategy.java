package com.demo.fusion.strategy;

import com.demo.fusion.model.dto.CharacterData;
import com.demo.fusion.util.PromptBuilder;
import org.springframework.stereotype.Component;

@Component("power")
public class PowerFocusStrategy implements PromptStrategy {

    @Override
    public String createPrompt(CharacterData marvel, CharacterData ignored) {
        return new PromptBuilder()
                .withBase("Generate an image showing the fusion's immense power as a Pokémon.")
                .addDescription(marvel.name() + " is a Marvel hero famous for " + marvel.description() + ".")
                .addStyle("Depict a powerful, dynamic pose with dramatic lighting and Pokémon-inspired powers.")
                .build();
    }
}
