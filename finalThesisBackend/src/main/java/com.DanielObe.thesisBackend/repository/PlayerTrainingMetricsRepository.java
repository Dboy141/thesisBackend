package com.DanielObe.thesisBackend.repository;

import com.DanielObe.thesisBackend.entity.PlayerTrainingMetrics;
import com.DanielObe.thesisBackend.entity.PlayerTrainingMetricsId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface PlayerTrainingMetricsRepository extends JpaRepository<PlayerTrainingMetrics, PlayerTrainingMetricsId> {

    @Query("SELECT p FROM PlayerTrainingMetrics p WHERE p.id.sessionId = :sessionId")
    List<PlayerTrainingMetrics> findBySessionId(Integer sessionId);

    @Query("SELECT p FROM PlayerTrainingMetrics p WHERE p.id.playerId = :playerId")
    List<PlayerTrainingMetrics> findByPlayerId(Integer playerId);
}
