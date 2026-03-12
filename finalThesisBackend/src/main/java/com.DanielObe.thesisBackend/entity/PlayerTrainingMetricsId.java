package com.DanielObe.thesisBackend.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class PlayerTrainingMetricsId implements Serializable {

    @Column(name = "player_id")
    private Integer playerId;

    @Column(name = "session_id")
    private Integer sessionId;

    public PlayerTrainingMetricsId() {
    }

    public PlayerTrainingMetricsId(Integer playerId, Integer sessionId) {
        this.playerId = playerId;
        this.sessionId = sessionId;
    }

    public Integer getPlayerId() {
        return playerId;
    }

    public void setPlayerId(Integer playerId) {
        this.playerId = playerId;
    }

    public Integer getSessionId() {
        return sessionId;
    }

    public void setSessionId(Integer sessionId) {
        this.sessionId = sessionId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof PlayerTrainingMetricsId that)) return false;
        return Objects.equals(playerId, that.playerId) &&
                Objects.equals(sessionId, that.sessionId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(playerId, sessionId);
    }
}