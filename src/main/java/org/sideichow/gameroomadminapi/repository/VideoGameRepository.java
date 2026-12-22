package org.sideichow.gameroomadminapi.repository;

import org.sideichow.gameroomadminapi.model.VideoGame;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VideoGameRepository extends JpaRepository<VideoGame, Long> {
}
