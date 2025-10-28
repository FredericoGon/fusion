package com.demo.fusion.client;

import com.demo.fusion.model.dto.CharacterData;
import com.demo.fusion.service.SourceType;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.math.BigInteger;
import java.security.MessageDigest;

@Slf4j
@Component
public class MarvelApiClient implements ApiClient {

    @Value("${marvel.public.key}")
    private String publicKey;

    @Value("${marvel.private.key}")
    private String privateKey;

    private final RestTemplate restTemplate = new RestTemplate();
    private static final String BASE_URL = "https://gateway.marvel.com/v1/public/characters";

    @Override
    public CharacterData fetchCharacter(String name) {
        try {
            String ts = String.valueOf(System.currentTimeMillis());
            String hash = md5(ts + privateKey + publicKey);

            String url = UriComponentsBuilder.fromHttpUrl(BASE_URL)
                    .queryParam("name", name)
                    .queryParam("ts", ts)
                    .queryParam("apikey", publicKey)
                    .queryParam("hash", hash)
                    .toUriString();

            var response = restTemplate.getForObject(url, MarvelResponseWrapper.class);

            if (response != null
                    && response.data != null
                    && !response.data.results.isEmpty()) {
                var result = response.data.results.get(0);
                return new CharacterData(result.name, result.description);
            }

            return new CharacterData(name, "No description found.");
        } catch (Exception e) {
            log.error("Failed to fetch Marvel character {}", name, e);
            return new CharacterData(name, "Error fetching description.");
        }
    }

    private String md5(String input) throws Exception {
        MessageDigest md = MessageDigest.getInstance("MD5");
        byte[] messageDigest = md.digest(input.getBytes());
        BigInteger no = new BigInteger(1, messageDigest);
        return String.format("%032x", no);
    }

    // Internal wrapper classes to map Marvel JSON
    private static class MarvelResponseWrapper {
        public DataWrapper data;
    }

    private static class DataWrapper {
        public java.util.List<CharacterResult> results;
    }

    private static class CharacterResult {
        public String name;
        public String description;
    }
}
