package org.sideichow.gameroomadminapi.repository;

import org.sideichow.gameroomadminapi.model.Game;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GameRepository extends JpaRepository<Game, Long> {
}
