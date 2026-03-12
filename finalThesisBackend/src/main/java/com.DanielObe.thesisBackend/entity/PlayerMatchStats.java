package com.DanielObe.thesisBackend.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "player_match_stats")
public class PlayerMatchStats {

    @EmbeddedId
    private PlayerMatchStatsId id;

    @Column(name = "minutes_played")
    private Integer minutesPlayed;

    @Column(name = "goals")
    private Integer goals;

    @Column(name = "assists")
    private Integer assists;

    @Column(name = "shots")
    private Integer shots;

    @Column(name = "shots_on_target")
    private Integer shotsOnTarget;

    @Column(name = "passes_attempted")
    private Integer passesAttempted;

    @Column(name = "passes_completed")
    private Integer passesCompleted;

    @Column(name = "key_passes")
    private Integer keyPasses;

    @Column(name = "tackles")
    private Integer tackles;

    @Column(name = "interceptions")
    private Integer interceptions;

    @Column(name = "duels_won")
    private Integer duelsWon;

    @Column(name = "yellow_cards")
    private Integer yellowCards;

    @Column(name = "red_cards")
    private Integer redCards;

    @Column(name = "rating")
    private BigDecimal rating;

    public PlayerMatchStats() {
    }

    public PlayerMatchStatsId getId() {
        return id;
    }

    public void setId(PlayerMatchStatsId id) {
        this.id = id;
    }

    public Integer getMinutesPlayed() {
        return minutesPlayed;
    }

    public void setMinutesPlayed(Integer minutesPlayed) {
        this.minutesPlayed = minutesPlayed;
    }

    public Integer getGoals() {
        return goals;
    }

    public void setGoals(Integer goals) {
        this.goals = goals;
    }

    public Integer getAssists() {
        return assists;
    }

    public void setAssists(Integer assists) {
        this.assists = assists;
    }

    public Integer getShots() {
        return shots;
    }

    public void setShots(Integer shots) {
        this.shots = shots;
    }

    public Integer getShotsOnTarget() {
        return shotsOnTarget;
    }

    public void setShotsOnTarget(Integer shotsOnTarget) {
        this.shotsOnTarget = shotsOnTarget;
    }

    public Integer getPassesAttempted() {
        return passesAttempted;
    }

    public void setPassesAttempted(Integer passesAttempted) {
        this.passesAttempted = passesAttempted;
    }

    public Integer getPassesCompleted() {
        return passesCompleted;
    }

    public void setPassesCompleted(Integer passesCompleted) {
        this.passesCompleted = passesCompleted;
    }

    public Integer getKeyPasses() {
        return keyPasses;
    }

    public void setKeyPasses(Integer keyPasses) {
        this.keyPasses = keyPasses;
    }

    public Integer getTackles() {
        return tackles;
    }

    public void setTackles(Integer tackles) {
        this.tackles = tackles;
    }

    public Integer getInterceptions() {
        return interceptions;
    }

    public void setInterceptions(Integer interceptions) {
        this.interceptions = interceptions;
    }

    public Integer getDuelsWon() {
        return duelsWon;
    }

    public void setDuelsWon(Integer duelsWon) {
        this.duelsWon = duelsWon;
    }

    public Integer getYellowCards() {
        return yellowCards;
    }

    public void setYellowCards(Integer yellowCards) {
        this.yellowCards = yellowCards;
    }

    public Integer getRedCards() {
        return redCards;
    }

    public void setRedCards(Integer redCards) {
        this.redCards = redCards;
    }

    public BigDecimal getRating() {
        return rating;
    }

    public void setRating(BigDecimal rating) {
        this.rating = rating;
    }
}