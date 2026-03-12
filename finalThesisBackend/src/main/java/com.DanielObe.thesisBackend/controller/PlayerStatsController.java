package com.DanielObe.thesisBackend.controller;

import com.DanielObe.thesisBackend.dto.PlayerStatsSummary;
import com.DanielObe.thesisBackend.entity.PlayerMatchStats;
import com.DanielObe.thesisBackend.repository.PlayerMatchStatsRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/player-stats")
public class PlayerStatsController {

    private final PlayerMatchStatsRepository statsRepository;

    public PlayerStatsController(PlayerMatchStatsRepository statsRepository) {
        this.statsRepository = statsRepository;
    }

    /*@GetMapping("/{playerId}")
    public PlayerStatsSummary getPlayerSummary(@PathVariable Integer playerId) {
        return statsRepository.getPlayerSummary(playerId);
    }*/

    @GetMapping("/{playerId}/matches")
    public List<PlayerMatchStats> getPlayerMatchStats(@PathVariable Integer playerId) {
        return statsRepository.findByPlayerId(playerId);
    }
}