package com.example.tictactoe.domain.service;

import com.example.tictactoe.domain.model.Game;
import com.example.tictactoe.domain.model.GameBoard;

public class GameServiceImpl implements GameService{
    @Override
    public GameBoard getNextMove(Game game) {
        return game.getBoard();
    }

    @Override
    public void validateBoard(Game game) {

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
