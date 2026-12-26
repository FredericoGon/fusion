package com.demo.fusion.model.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "fusion_results")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FusionResult {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", updatable = false, nullable = false, columnDefinition = "uuid")
    private UUID id;

    @Column(name = "transaction_id", nullable = false, unique = true, updatable = false)
    private String transactionId;

    @Column(name = "character_name", nullable = false)
    private String marvelCharacter;

    @Column(name = "strategy", nullable = false)
    private String strategy;

    @Column(name = "prompt", columnDefinition = "TEXT", length = 1000)
    private String prompt;

    @Column(name = "image_url")
    private String imageUrl;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "status", nullable = false)
    private String status;
}
