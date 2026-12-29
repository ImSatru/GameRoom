package org.sideichow.gameroomadminapi.service;

import lombok.AllArgsConstructor;
import org.sideichow.gameroomadminapi.exception.EmptyResourceException;
import org.sideichow.gameroomadminapi.exception.ResourceNotFoundException;
import org.sideichow.gameroomadminapi.model.Game;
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
                .orElseThrow(() -> new RuntimeException("Game with id " + id + " not found"));
    }

    public List<Game> getAllGames() {
        if (gameRepository.findAll().isEmpty()){
            throw new EmptyResourceException("No games found");
        }

        return gameRepository.findAll();
    }

    public List<Game> getActiveGames() {
        return gameRepository.findByActiveTrue();
    }

    public Game createGame(Game game) {
        return gameRepository.save(game);
    }

    public Game setActive(Long id){
        if (!gameRepository.existsById(id)){
            throw new RuntimeException("Game with id " + id + " not found");
        }
        if (gameRepository.existsByIdAndActiveTrue(id)){
            throw new RuntimeException("Game with id " + id + " is already active");
        }
        return gameRepository.findById(id).map(game -> {
            game.setActive(true);
            return gameRepository.save(game);
        }).orElseThrow(() -> new RuntimeException("Game with id " + id + " not found"));
    }

    public Game setInactive(Long id){
        if (!gameRepository.existsById(id)){
            throw new RuntimeException("Game with id " + id + " not found");
        }
        if (!gameRepository.existsByIdAndActiveTrue(id)){
            throw new RuntimeException("Game with id " + id + " is already inactive");
        }
        return gameRepository.findById(id).map(game -> {
            game.setActive(false);
            return gameRepository.save(game);
        }).orElseThrow(() -> new RuntimeException("Game with id " + id + " not found"));
    }



}
