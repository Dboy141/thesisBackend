package com.DanielObe.thesisBackend.repository;

import com.DanielObe.thesisBackend.entity.TrainingSession;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TrainingSessionRepository extends JpaRepository<TrainingSession, Integer> {

    List<TrainingSession> findAllByOrderBySessionDateAsc();
}