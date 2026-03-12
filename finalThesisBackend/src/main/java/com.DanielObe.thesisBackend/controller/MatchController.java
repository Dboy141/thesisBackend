package com.DanielObe.thesisBackend.controller;

import com.DanielObe.thesisBackend.entity.MatchGame;
import com.DanielObe.thesisBackend.repository.MatchGameRepository;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/matches")
public class MatchController {

    private final MatchGameRepository matchGameRepository;

    public MatchController(MatchGameRepository matchGameRepository) {
        this.matchGameRepository = matchGameRepository;
    }

    @GetMapping
    public List<MatchGame> getAllMatches() {
        return matchGameRepository.findAllByOrderByMatchDateAsc();
    }

    @GetMapping("/next")
    public MatchGame getNextMatch() {
        return matchGameRepository
                .findFirstByMatchDateAfterOrderByMatchDateAsc(LocalDateTime.now())
                .orElse(null);
    }
}