package com.example.tictactoe.domain.service;

import com.example.tictactoe.datasource.repository.GameRepository;
import com.example.tictactoe.domain.model.Game;
import com.example.tictactoe.domain.model.GameBoard;

public class GameServiceImpl implements GameService{

    private final GameRepository repository;

    public GameServiceImpl(GameRepository repository) {
        this.repository = repository;
    }

    @Override
    public GameBoard getNextMove(Game game) {
        return game.getBoard();
    }

    @Override
    public void validateBoard(Game game) {
        Game saved = repository.get(game.getId());
        if (saved == null) {
            throw new IllegalArgumentException("Game not found: " + game.getId());
        }

        int[][] savedField = saved.getBoard().getField();
        int[][] newField = game.getBoard().getField();

        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                if (savedField[row][col] != 0 && savedField[row][col] != newField[row][col]) {
                    throw new IllegalArgumentException(
                            "Occupied cell [" + row + "][" + col + "] was modified");
                }
            }
        }
    }

    @Override
    public boolean isGameEnded(Game game) {
        int [][] f = game.getBoard().getField();
        int [][] lines = {
                {f[0][0], f[0][1], f[0][2]},  // строки
                {f[1][0], f[1][1], f[1][2]},
                {f[2][0], f[2][1], f[2][2]},
                {f[0][0], f[1][0], f[2][0]},  // столбцы
                {f[0][1], f[1][1], f[2][1]},
                {f[0][2], f[1][2], f[2][2]},
                {f[0][0], f[1][1], f[2][2]},  // диагонали
                {f[0][2], f[1][1], f[2][0]}
        };

        for(int[] line : lines){
            if (line[0] != 0 && line[0] == line[1] && line[1]==line[2]){
                return true;
            }
        }

        for(int[] row : f){
            for(int cell : row){
                if(cell ==0){
                    return false;
                }
            }
        }
        return true;
    }
}
