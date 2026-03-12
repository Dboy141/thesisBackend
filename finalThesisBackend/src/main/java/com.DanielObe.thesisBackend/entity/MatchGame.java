package com.DanielObe.thesisBackend.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "match_game")
public class MatchGame {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "match_id")
    private Integer matchId;

    @Column(name = "match_date")
    private LocalDateTime matchDate;

    @Column(name = "opponent")
    private String opponent;

    @Column(name = "home_away")
    private String homeAway;

    @Column(name = "competition")
    private String competition;

    @Column(name = "venue")
    private String venue;

    @Column(name = "team_goals")
    private Integer teamGoals;

    @Column(name = "opponent_goals")
    private Integer opponentGoals;

    @Column(name = "notes")
    private String notes;

    public MatchGame() {
    }

    public MatchGame(Integer matchId, LocalDateTime matchDate, String opponent, String homeAway,
                     String competition, String venue, Integer teamGoals,
                     Integer opponentGoals, String notes) {
        this.matchId = matchId;
        this.matchDate = matchDate;
        this.opponent = opponent;
        this.homeAway = homeAway;
        this.competition = competition;
        this.venue = venue;
        this.teamGoals = teamGoals;
        this.opponentGoals = opponentGoals;
        this.notes = notes;
    }

    public Integer getMatchId() {
        return matchId;
    }

    public void setMatchId(Integer matchId) {
        this.matchId = matchId;
    }

    public LocalDateTime getMatchDate() {
        return matchDate;
    }

    public void setMatchDate(LocalDateTime matchDate) {
        this.matchDate = matchDate;
    }

    public String getOpponent() {
        return opponent;
    }

    public void setOpponent(String opponent) {
        this.opponent = opponent;
    }

    public String getHomeAway() {
        return homeAway;
    }

    public void setHomeAway(String homeAway) {
        this.homeAway = homeAway;
    }

    public String getCompetition() {
        return competition;
    }

    public void setCompetition(String competition) {
        this.competition = competition;
    }

    public String getVenue() {
        return venue;
    }

    public void setVenue(String venue) {
        this.venue = venue;
    }

    public Integer getTeamGoals() {
        return teamGoals;
    }

    public void setTeamGoals(Integer teamGoals) {
        this.teamGoals = teamGoals;
    }

    public Integer getOpponentGoals() {
        return opponentGoals;
    }

    public void setOpponentGoals(Integer opponentGoals) {
        this.opponentGoals = opponentGoals;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}