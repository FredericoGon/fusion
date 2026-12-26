package com.demo.fusion.client;

import com.demo.fusion.model.dto.ImageResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Slf4j
@Component
public class ImageApiClient {

    public static final String PLACEHOLDER_URL = "https://placeholder.com/404.png";

    @Value("${image.api.url}")
    private String apiUrl;

    @Value("${image.api.key}")
    private String apiKey;

    private final RestTemplate restTemplate = new RestTemplate();

    public ImageResponse generateImage(String prompt) {
        try {
            // Example for Hugging Face text-to-image endpoint
            var payload = Map.of("inputs", prompt);
            var headers = new org.springframework.http.HttpHeaders();
            headers.set("Authorization", "Bearer " + apiKey);
            headers.set("Content-Type", "application/json");
            var entity = new org.springframework.http.HttpEntity<>(payload, headers);

            var response = restTemplate.postForObject(apiUrl, entity, Map.class);

            // Assuming API returns a JSON with "image_url" key
            String imageUrl = (String) response.get("image_url");
            return new ImageResponse(imageUrl != null ? imageUrl : PLACEHOLDER_URL);

        } catch (Exception e) {
            log.error("Failed to generate image for prompt: {}", prompt, e);
            return new ImageResponse(PLACEHOLDER_URL);
        }
    }
}
