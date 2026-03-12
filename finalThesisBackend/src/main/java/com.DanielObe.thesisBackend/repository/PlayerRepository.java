package com.DanielObe.thesisBackend.repository;

import com.DanielObe.thesisBackend.entity.Player;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlayerRepository extends JpaRepository<Player, Integer> {

}
