package com.DanielObe.thesisBackend.repository;

import com.DanielObe.thesisBackend.entity.Video;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VideoRepository extends JpaRepository<Video, Integer> {

    List<Video> findByPlayerId(Integer playerId);

    List<Video> findByMatchId(Integer matchId);
}