package com.demo.fusion.client;

import com.demo.fusion.model.dto.CharacterData;

public interface ApiClient {
    CharacterData fetchCharacter(String name);
}
