package com.DanielObe.thesisBackend.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class PlayerMatchStatsId implements Serializable {

    @Column(name = "player_id")
    private Integer playerId;

    @Column(name = "match_id")
    private Integer matchId;

    public PlayerMatchStatsId() {
    }

    public PlayerMatchStatsId(Integer playerId, Integer matchId) {
        this.playerId = playerId;
        this.matchId = matchId;
    }

    public Integer getPlayerId() {
        return playerId;
    }

    public void setPlayerId(Integer playerId) {
        this.playerId = playerId;
    }

    public Integer getMatchId() {
        return matchId;
    }

    public void setMatchId(Integer matchId) {
        this.matchId = matchId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof PlayerMatchStatsId that)) return false;
        return Objects.equals(playerId, that.playerId) &&
                Objects.equals(matchId, that.matchId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(playerId, matchId);
    }
}
