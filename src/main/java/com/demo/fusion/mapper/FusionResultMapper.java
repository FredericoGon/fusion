package com.demo.fusion.mapper;

import com.demo.fusion.model.dto.FusionMessage;
import com.demo.fusion.model.dto.ImageResponse;
import com.demo.fusion.model.entity.FusionResult;
import com.demo.fusion.model.enums.StrategyType;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.time.LocalDateTime;

@Mapper(componentModel = "spring", imports = LocalDateTime.class)
public interface FusionResultMapper {

    FusionResultMapper INSTANCE = Mappers.getMapper(FusionResultMapper.class);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdAt", expression = "java(LocalDateTime.now())")
    @Mapping(target = "imageUrl", source = "imageResponse.url")
    @Mapping(target = "strategy", source = "strategy")
    FusionResult toEntity(
            FusionMessage message,
            StrategyType strategy,
            String prompt,
            ImageResponse imageResponse,
            String transactionId,
            String status
    );
}
