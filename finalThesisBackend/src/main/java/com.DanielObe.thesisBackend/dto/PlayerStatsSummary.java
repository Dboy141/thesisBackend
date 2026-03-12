package com.DanielObe.thesisBackend.dto;

public class PlayerStatsSummary {

    private Integer playerId;
    private Long matchesPlayed;
    private Long totalMinutes;
    private Long totalGoals;
    private Long totalAssists;
    private Long totalShots;
    private Long shotsOnTarget;
    private Long passesAttempted;
    private Long passesCompleted;
    private Long keyPasses;
    private Long tackles;
    private Long interceptions;
    private Long duelsWon;
    private Double averageRating;

    public PlayerStatsSummary(Integer playerId,
                              Long matchesPlayed,
                              Long totalMinutes,
                              Long totalGoals,
                              Long totalAssists,
                              Long totalShots,
                              Long shotsOnTarget,
                              Long passesAttempted,
                              Long passesCompleted,
                              Long keyPasses,
                              Long tackles,
                              Long interceptions,
                              Long duelsWon,
                              Double averageRating) {
        this.playerId = playerId;
        this.matchesPlayed = matchesPlayed;
        this.totalMinutes = totalMinutes;
        this.totalGoals = totalGoals;
        this.totalAssists = totalAssists;
        this.totalShots = totalShots;
        this.shotsOnTarget = shotsOnTarget;
        this.passesAttempted = passesAttempted;
        this.passesCompleted = passesCompleted;
        this.keyPasses = keyPasses;
        this.tackles = tackles;
        this.interceptions = interceptions;
        this.duelsWon = duelsWon;
        this.averageRating = averageRating;
    }

    public Integer getPlayerId() {
        return playerId;
    }

    public Long getMatchesPlayed() {
        return matchesPlayed;
    }

    public Long getTotalMinutes() {
        return totalMinutes;
    }

    public Long getTotalGoals() {
        return totalGoals;
    }

    public Long getTotalAssists() {
        return totalAssists;
    }

    public Long getTotalShots() {
        return totalShots;
    }

    public Long getShotsOnTarget() {
        return shotsOnTarget;
    }

    public Long getPassesAttempted() {
        return passesAttempted;
    }

    public Long getPassesCompleted() {
        return passesCompleted;
    }

    public Long getKeyPasses() {
        return keyPasses;
    }

    public Long getTackles() {
        return tackles;
    }

    public Long getInterceptions() {
        return interceptions;
    }

    public Long getDuelsWon() {
        return duelsWon;
    }

    public Double getAverageRating() {
        return averageRating;
    }
}