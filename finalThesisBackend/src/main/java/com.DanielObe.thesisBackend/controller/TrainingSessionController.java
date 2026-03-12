package com.DanielObe.thesisBackend.controller;

import com.DanielObe.thesisBackend.entity.TrainingSession;
import com.DanielObe.thesisBackend.repository.TrainingSessionRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/training-sessions")
public class TrainingSessionController {

    private final TrainingSessionRepository trainingSessionRepository;

    public TrainingSessionController(TrainingSessionRepository trainingSessionRepository) {
        this.trainingSessionRepository = trainingSessionRepository;
    }

    @GetMapping
    public List<TrainingSession> getAllTrainingSessions() {
        return trainingSessionRepository.findAllByOrderBySessionDateAsc();
    }
}
