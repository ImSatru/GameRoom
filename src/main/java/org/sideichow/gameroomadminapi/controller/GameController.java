package org.sideichow.gameroomadminapi.controller;

import lombok.AllArgsConstructor;
import org.sideichow.gameroomadminapi.service.GameService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
@RequestMapping("api/games")
public class GameController {
    private final GameService gameService;
}
