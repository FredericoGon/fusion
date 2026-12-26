package com.demo.fusion.controller;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.demo.fusion.model.dto.FusionResultDto;
import com.demo.fusion.service.FusionResultService;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(FusionResultController.class)
class FusionResultControllerTests {

    @Autowired
    private MockMvc mvc;

    @MockitoBean
    private FusionResultService service;

    @ParameterizedTest
    @CsvSource({"SUCCESS, 200", "PENDING, 202", "FAILED, 500"})
    void answersWithTheCodeForTheFusionStatus(String fusionStatus, int httpStatus) throws Exception {
        var id = UUID.randomUUID();
        var result = new FusionResultDto(id, fusionStatus, LocalDateTime.of(2026, 1, 2, 3, 4, 5));
        when(service.findByTransactionId("7")).thenReturn(Optional.of(result));

        mvc.perform(get("/api/fusion/by-transaction/7"))
                .andExpect(status().is(httpStatus))
                .andExpect(jsonPath("$.id").value(id.toString()))
                .andExpect(jsonPath("$.status").value(fusionStatus))
                .andExpect(jsonPath("$.createdAt").value("2026-01-02T03:04:05"));
    }

    @Test
    void answersNotFoundForAnUnknownTransaction() throws Exception {
        when(service.findByTransactionId("7")).thenReturn(Optional.empty());

        mvc.perform(get("/api/fusion/by-transaction/7"))
                .andExpect(status().isNotFound())
                .andExpect(content().string(""));
    }
}
