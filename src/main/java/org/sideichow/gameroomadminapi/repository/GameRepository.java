package org.sideichow.gameroomadminapi.repository;

import org.sideichow.gameroomadminapi.model.Game;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface GameRepository extends JpaRepository<Game, Long> {

    List<Game> findByActiveTrue();
    boolean existsByIdAndActiveTrue(Long id);
}
