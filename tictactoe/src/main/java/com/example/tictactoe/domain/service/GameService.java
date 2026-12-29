package com.example.tictactoe.domain.service;

import com.example.tictactoe.domain.model.Game;
import com.example.tictactoe.domain.model.GameBoard;

public interface GameService {
    GameBoard getNextMove(Game game);
    void validateBoard(Game game);
    boolean isGameEnded(Game game);
}
