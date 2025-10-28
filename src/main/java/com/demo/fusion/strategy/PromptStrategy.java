package com.demo.fusion.strategy;

import com.demo.fusion.model.dto.CharacterData;

public interface PromptStrategy {
    String createPrompt(CharacterData marvel, CharacterData ignored);
}
