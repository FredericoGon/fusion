package com.demo.fusion.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

import com.demo.fusion.client.ImageApiClient;
import com.demo.fusion.client.MarvelApiClient;
import com.demo.fusion.model.dto.CharacterData;
import com.demo.fusion.model.dto.FusionMessage;
import com.demo.fusion.model.dto.FusionResultDto;
import com.demo.fusion.model.dto.ImageResponse;
import com.demo.fusion.model.entity.FusionResult;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

@SpringBootTest
class FusionServiceTests {

    @Autowired
    private FusionService fusionService;

    @Autowired
    private FusionResultService resultService;

    @MockitoBean
    private MarvelApiClient marvelApiClient;

    @MockitoBean
    private ImageApiClient imageApiClient;

    @Test
    void savesAFusionThatCanBeFoundByItsTransactionId() {
        FusionResult saved = processWithImage("https://images.example/fusion.png");

        assertThat(saved.getStrategy()).isEqualTo("BALANCED");
        assertThat(resultService.findByTransactionId(saved.getTransactionId()))
                .get()
                .extracting(FusionResultDto::id, FusionResultDto::status)
                .containsExactly(saved.getId(), "SUCCESS");
    }

    @Test
    void marksTheFusionAsFailedWhenNoImageWasGenerated() {
        FusionResult saved = processWithImage(ImageApiClient.PLACEHOLDER_URL);

        assertThat(resultService.findByTransactionId(saved.getTransactionId()))
                .get()
                .extracting(FusionResultDto::status)
                .isEqualTo("FAILED");
    }

    private FusionResult processWithImage(String url) {
        when(marvelApiClient.fetchCharacter("Iron Man")).thenReturn(new CharacterData("Iron Man", "his armour"));
        when(imageApiClient.generateImage(anyString())).thenReturn(new ImageResponse(url));
        return fusionService.processFusion(new FusionMessage("Iron Man", null));
    }
}
