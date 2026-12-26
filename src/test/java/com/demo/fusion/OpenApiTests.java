package com.demo.fusion;

import static org.hamcrest.Matchers.containsInAnyOrder;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class OpenApiTests {

    private static final String LOOKUP = "$.paths['/api/fusion/by-transaction/{transactionId}'].get";

    @Autowired
    private MockMvc mvc;

    @Test
    void describesEveryResponseOfTheLookup() throws Exception {
        mvc.perform(get("/v3/api-docs"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.info.title").value("Fusion API"))
                .andExpect(jsonPath(LOOKUP + ".responses.keys()").value(containsInAnyOrder("200", "202", "404", "500")))
                .andExpect(jsonPath(LOOKUP + ".responses.200.content['application/json'].schema.$ref")
                        .value("#/components/schemas/FusionResultDto"))
                .andExpect(jsonPath(LOOKUP + ".responses.404.content").doesNotExist());
    }
}
