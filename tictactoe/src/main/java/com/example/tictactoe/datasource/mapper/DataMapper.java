package com.example.tictactoe.datasource.mapper;

import com.example.tictactoe.datasource.model.GameBoardData;
import com.example.tictactoe.datasource.model.GameData;
import com.example.tictactoe.domain.model.Game;
import com.example.tictactoe.domain.model.GameBoard;

public class DataMapper {

    public GameData toData(Game game) {
        GameBoardData boardData = new GameBoardData(copy(game.getBoard().getField()));
        return new GameData(game.getId(), boardData);
    }

    public Game toDomain(GameData data) {
        GameBoard board = new GameBoard(copy(data.getBoard().getField()));
        return new Game(data.getId(), board);
    }

    private int[][] copy(int[][] field) {
        int[][] result = new int[field.length][];
        for (int i = 0; i < field.length; i++) {
            result[i] = field[i].clone();
        }
        return result;
    }
}
