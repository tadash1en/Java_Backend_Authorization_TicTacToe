package com.example.tictactoe.datasource.repository;

import com.example.tictactoe.domain.model.Game;

import java.util.UUID;

public interface GameRepository {
    void save(Game game);
    Game get(UUID id);
}
