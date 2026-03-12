package com.DanielObe.thesisBackend.repository;

import com.DanielObe.thesisBackend.dto.PlayerStatsSummary;
import com.DanielObe.thesisBackend.entity.PlayerMatchStats;
import com.DanielObe.thesisBackend.entity.PlayerMatchStatsId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface PlayerMatchStatsRepository extends JpaRepository<PlayerMatchStats, PlayerMatchStatsId> {

    @Query("SELECT p FROM PlayerMatchStats p WHERE p.id.matchId = :matchId")
    List<PlayerMatchStats> findByMatchId(Integer matchId);

    @Query("SELECT p FROM PlayerMatchStats p WHERE p.id.playerId = :playerId")
    List<PlayerMatchStats> findByPlayerId(Integer playerId);


}