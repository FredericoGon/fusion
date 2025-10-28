package com.demo.fusion.service;

import com.demo.fusion.client.ApiClientFactory;
import com.demo.fusion.client.ImageApiClient;
import com.demo.fusion.mapper.FusionResultMapper;
import com.demo.fusion.model.dto.FusionMessage;
import com.demo.fusion.model.entity.FusionResult;
import com.demo.fusion.model.enums.StrategyType;
import com.demo.fusion.repository.FusionResultRepository;
import com.demo.fusion.strategy.PromptStrategyContext;
import com.demo.fusion.util.FusionIdGenerator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class FusionService {

    private final ApiClientFactory apiClientFactory;
    private final PromptStrategyContext promptStrategyContext;
    private final ImageApiClient imageApiClient;
    private final FusionResultRepository fusionRepo;
    private final FusionResultMapper mapper;
    private final FusionIdGenerator idGenerator;

    @Transactional
    public FusionResult processFusion(FusionMessage msg) {
        log.info("Starting fusion process for {}", msg.marvelCharacter());

        var marvelData = apiClientFactory
                .getClient(SourceType.MARVEL)
                .fetchCharacter(msg.marvelCharacter());

        StrategyType strategy = msg.strategy() != null ? msg.strategy() : StrategyType.BALANCED;
        String prompt = promptStrategyContext.executeStrategy(
                strategy.name().toLowerCase(), marvelData, null
        );

        var imageResponse = imageApiClient.generateImage(prompt);

        FusionResult entity = mapper.toEntity(msg, prompt, imageResponse);
        entity.setId(idGenerator.generateId());

        fusionRepo.save(entity);

        log.info("Fusion completed successfully for {}", msg.marvelCharacter());
        return entity;
    }
}
