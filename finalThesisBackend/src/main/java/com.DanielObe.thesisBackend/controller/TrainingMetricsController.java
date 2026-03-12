package com.DanielObe.thesisBackend.controller;

import com.DanielObe.thesisBackend.entity.PlayerTrainingMetrics;
import com.DanielObe.thesisBackend.repository.PlayerTrainingMetricsRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/training-metrics")
public class TrainingMetricsController {

    private final PlayerTrainingMetricsRepository metricsRepository;

    public TrainingMetricsController(PlayerTrainingMetricsRepository metricsRepository) {
        this.metricsRepository = metricsRepository;
    }

    @GetMapping("/session/{sessionId}")
    public List<PlayerTrainingMetrics> getBySessionId(@PathVariable Integer sessionId) {
        return metricsRepository.findBySessionId(sessionId);
    }

    @GetMapping("/player/{playerId}")
    public List<PlayerTrainingMetrics> getByPlayerId(@PathVariable Integer playerId) {
        return metricsRepository.findByPlayerId(playerId);
    }
}