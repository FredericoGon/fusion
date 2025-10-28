package com.demo.fusion.strategy;

import com.demo.fusion.model.dto.CharacterData;
import com.demo.fusion.util.PromptBuilder;
import org.springframework.stereotype.Component;

@Component("humor")
public class HumorPromptStrategy implements PromptStrategy {

    @Override
    public String createPrompt(CharacterData marvel, CharacterData ignored) {
        return new PromptBuilder()
                .withBase("Create a humorous cartoon-style image of a Marvel character as a Pokémon.")
                .addDescription(marvel.name() + " is known for " + marvel.description() + ".")
                .addStyle("Make it playful, colorful, and funny, exaggerating Pokémon features in a whimsical way.")
                .build();
    }
}
