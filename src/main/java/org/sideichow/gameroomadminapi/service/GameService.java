package org.sideichow.gameroomadminapi.service;

import lombok.AllArgsConstructor;
import org.sideichow.gameroomadminapi.repository.GameRepository;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class GameService {
    private final GameRepository gameRepository;
}
