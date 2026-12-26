package com.demo.fusion.repository;

import com.demo.fusion.model.entity.FusionResult;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface FusionResultRepository extends JpaRepository<FusionResult, UUID> {
    Optional<FusionResult> findByTransactionId(String transactionId);
}
