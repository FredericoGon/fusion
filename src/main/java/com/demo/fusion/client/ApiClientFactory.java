package com.demo.fusion.client;

import com.demo.fusion.service.SourceType;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ApiClientFactory {

    private final MarvelApiClient marvelClient;

    public ApiClient getClient(SourceType source) {
        if (source == SourceType.MARVEL) return marvelClient;
        throw new UnsupportedOperationException("Only Marvel API supported in this version.");
    }
}
