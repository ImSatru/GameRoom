package org.sideichow.gameroomadminapi.service;

import lombok.AllArgsConstructor;
import org.sideichow.gameroomadminapi.exception.EmptyResourceException;
import org.sideichow.gameroomadminapi.exception.ResourceNotFoundException;
import org.sideichow.gameroomadminapi.model.Game;
import org.sideichow.gameroomadminapi.model.VideoGame;
import org.sideichow.gameroomadminapi.repository.GameRepository;
import org.sideichow.gameroomadminapi.repository.VideoGameRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class GameService {
    private final GameRepository gameRepository;
    private final VideoGameRepository videoGameRepository;

    public Game getGameById(Long id) {
        return gameRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Game with id " + id + " not found"));
    }

    public List<Game> getAllGames() {
        if (gameRepository.findAll().isEmpty()){
            throw new EmptyResourceException("No games found");
        }

        return gameRepository.findAll();
    }

    public List<Game> getActiveGames() {
        if (gameRepository.findByActiveTrue().isEmpty()){
            throw new EmptyResourceException("No active games found");
        }
        return gameRepository.findByActiveTrue();
    }

    public Game createGame(Game game) {
        if (gameRepository.existsById(game.getId())){
            throw new RuntimeException("Game with id: " + game.getId() + " already exists");
        }
        if (!videoGameRepository.existsById(game.getVideoGame().getId())){
            throw new ResourceNotFoundException("Videogame with id: " + game.getVideoGame().getId() + " not found");

        }

        return gameRepository.save(game);
    }

    public Game setActive(Long id) {
        Game game = gameRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Game with id " + id + " not found"));
        if (Boolean.TRUE.equals(game.getActive())) {
            throw new RuntimeException("Game with id " + id + " is already active");
        }
        game.setActive(true);
        return gameRepository.save(game);
    }

    public Game setInactive(Long id) {
        Game game = gameRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Game with id " + id + " not found"));
        if (!Boolean.TRUE.equals(game.getActive())) {
            throw new RuntimeException("Game with id " + id + " is already inactive");
        }
        game.setActive(false);
        return gameRepository.save(game);
    }



}
