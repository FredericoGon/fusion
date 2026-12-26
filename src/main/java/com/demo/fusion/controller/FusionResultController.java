package com.demo.fusion.controller;

import com.demo.fusion.model.dto.FusionResultDto;
import com.demo.fusion.service.FusionResultService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/fusion")
public class FusionResultController {
    private final FusionResultService service;

    public FusionResultController(FusionResultService service) {
        this.service = service;
    }

    // Switch expression: map status to different HTTP responses
    @Operation(summary = "Find a fusion result by its transaction ID")
    @ApiResponse(responseCode = "200", description = "The fusion finished")
    @ApiResponse(responseCode = "202", description = "The fusion is still pending")
    @ApiResponse(responseCode = "404", description = "No fusion has this transaction ID", content = @Content)
    @ApiResponse(responseCode = "500", description = "The fusion failed")
    @GetMapping("/by-transaction/{transactionId}")
    public ResponseEntity<FusionResultDto> getByTransaction(@PathVariable String transactionId) {
        Optional<FusionResultDto> found = service.findByTransactionId(transactionId);

        return found.map(dto -> {
            String status = dto.status();
            return switch (status) {
                case "SUCCESS" -> ResponseEntity.ok(dto);
                case "PENDING" -> ResponseEntity.status(202).body(dto);
                case "FAILED" -> ResponseEntity.status(500).body(dto);
                default -> ResponseEntity.ok(dto);
            };
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }
}