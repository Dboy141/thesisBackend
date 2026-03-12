package com.DanielObe.thesisBackend.repository;

import com.DanielObe.thesisBackend.entity.MatchGame;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface MatchGameRepository extends JpaRepository<MatchGame, Integer> {

    List<MatchGame> findAllByOrderByMatchDateAsc();

    Optional<MatchGame> findFirstByMatchDateAfterOrderByMatchDateAsc(LocalDateTime now);
}