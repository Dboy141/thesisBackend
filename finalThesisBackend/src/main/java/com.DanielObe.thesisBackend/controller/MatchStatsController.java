package com.DanielObe.thesisBackend.controller;

import com.DanielObe.thesisBackend.entity.PlayerMatchStats;
import com.DanielObe.thesisBackend.repository.PlayerMatchStatsRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/match-stats")
public class MatchStatsController {

    private final PlayerMatchStatsRepository statsRepository;

    public MatchStatsController(PlayerMatchStatsRepository statsRepository) {
        this.statsRepository = statsRepository;
    }

    @GetMapping("/{matchId}")
    public List<PlayerMatchStats> getMatchStats(@PathVariable Integer matchId) {
        return statsRepository.findByMatchId(matchId);
    }
}