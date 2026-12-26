package com.demo.fusion.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import com.demo.fusion.model.dto.FusionResultDto;
import com.demo.fusion.model.entity.FusionResult;
import com.demo.fusion.repository.FusionResultRepository;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class FusionResultServiceTests {

    private final FusionResult oldest = result("SUCCESS", 1);
    private final FusionResult newest = result("FAILED", 3);
    private final FusionResult middle = result("SUCCESS", 2);

    private final FusionResultRepository repository = mock(FusionResultRepository.class);
    private final FusionResultService service = new FusionResultService(repository);

    @BeforeEach
    void storeResults() {
        when(repository.findAll()).thenReturn(List.of(oldest, newest, middle));
    }

    @Test
    void listsOnlySuccessfulResults() {
        assertThat(service.getSuccessfulResults())
                .extracting(FusionResultDto::id)
                .containsExactly(oldest.getId(), middle.getId());
    }

    @Test
    void queuesTheMostRecentResultsFirstUpToTheLimit() {
        assertThat(service.buildRecentQueue(2))
                .extracting(FusionResultDto::id)
                .containsExactly(newest.getId(), middle.getId());
    }

    private static FusionResult result(String status, int day) {
        return FusionResult.builder()
                .id(UUID.randomUUID())
                .status(status)
                .createdAt(LocalDateTime.of(2026, 1, day, 0, 0))
                .build();
    }
}
