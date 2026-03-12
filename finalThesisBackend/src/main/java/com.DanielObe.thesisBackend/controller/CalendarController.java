package com.DanielObe.thesisBackend.controller;

import com.DanielObe.thesisBackend.dto.CalendarItem;
import com.DanielObe.thesisBackend.entity.MatchGame;
import com.DanielObe.thesisBackend.entity.TrainingSession;
import com.DanielObe.thesisBackend.repository.MatchGameRepository;
import com.DanielObe.thesisBackend.repository.TrainingSessionRepository;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@RestController
@RequestMapping("/api/calendar")
public class CalendarController {

    private final MatchGameRepository matchGameRepository;
    private final TrainingSessionRepository trainingSessionRepository;

    public CalendarController(MatchGameRepository matchGameRepository,
                              TrainingSessionRepository trainingSessionRepository) {
        this.matchGameRepository = matchGameRepository;
        this.trainingSessionRepository = trainingSessionRepository;
    }

    @GetMapping
    public List<CalendarItem> getCalendarItems() {
        List<CalendarItem> items = new ArrayList<>();

        for (MatchGame match : matchGameRepository.findAllByOrderByMatchDateAsc()) {
            items.add(new CalendarItem(
                    "MATCH",
                    match.getMatchDate(),
                    "vs " + match.getOpponent(),
                    match.getCompetition() + " | " + match.getHomeAway()
            ));
        }

        for (TrainingSession session : trainingSessionRepository.findAllByOrderBySessionDateAsc()) {
            items.add(new CalendarItem(
                    "TRAINING",
                    session.getSessionDate(),
                    session.getSessionType(),
                    session.getDurationMin() + " min"
            ));
        }

        items.sort(Comparator.comparing(CalendarItem::getDateTime));
        return items;
    }
}