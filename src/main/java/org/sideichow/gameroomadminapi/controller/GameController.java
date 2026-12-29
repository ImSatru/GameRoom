package org.sideichow.gameroomadminapi.controller;

import lombok.AllArgsConstructor;
import org.sideichow.gameroomadminapi.model.Game;
import org.sideichow.gameroomadminapi.service.GameService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("api/games")
public class GameController {
    private final GameService gameService;

    @GetMapping("/search/{id}")
    public Game getGameById(@PathVariable Long id) {
        return gameService.getGameById(id);
    }

    @GetMapping("/getAll")
    public List<Game> getAllGames() {
        return gameService.getAllGames();
    }

    @GetMapping("/getActiveGames")
    public List<Game> getActiveGames() {
        return gameService.getActiveGames();
    }

    @PostMapping("/createGame")
    public Game createGame(@RequestBody Game game) {
        return gameService.createGame(game);
    }

    @PatchMapping("/updateGame/setActive/{id}")
    public Game setActive(@PathVariable Long id) {
        return gameService.setActive(id);
    }

    @PatchMapping("/updateGame/setInactive/{id}")
    public Game setInactive(@PathVariable Long id) {
        return gameService.setInactive(id);
    }
}
