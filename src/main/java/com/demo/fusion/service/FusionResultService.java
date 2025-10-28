package com.demo.fusion.service;

import com.demo.fusion.model.dto.FusionResultDto;
import com.demo.fusion.model.entity.FusionResult;
import com.demo.fusion.repository.FusionResultRepository;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class FusionResultService {
    private final FusionResultRepository repo;

    public FusionResultService(FusionResultRepository repo) {
        this.repo = repo;
    }

    // Stream + ArrayList: filter successful results, map to DTO, collect into ArrayList for random access
    public List<FusionResultDto> getSuccessfulResults() {
        return repo.findAll().stream()
            .filter(fr -> "SUCCESS".equals(fr.getStatus()))
            .map(this::toDto)
            .collect(Collectors.toCollection(ArrayList::new));
    }

    // Optional: handle repository lookup that returns Optional<FusionResult>
    public Optional<FusionResultDto> findByTransactionId(String txId) {
        return repo.findByTransactionId(txId)
            .map(this::toDto);
    }

    // LinkedList: maintain a recent-history queue (fast insert/remove at head)
    public Deque<FusionResultDto> buildRecentQueue(int limit) {
        Deque<FusionResultDto> queue = new LinkedList<>();
        repo.findAll().stream()
            .sorted(Comparator.comparing(FusionResult::getCreatedAt).reversed())
            .limit(limit)
            .map(this::toDto)
            .forEach(dto -> queue.addLast(dto)); // efficient for LinkedList
        return queue;
    }

    private FusionResultDto toDto(FusionResult fr) {
        return new FusionResultDto(fr.getId(), fr.getStatus(), fr.getCreatedAt());
    }


}