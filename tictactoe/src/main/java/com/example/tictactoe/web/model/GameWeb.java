package com.example.tictactoe.web.model;

import java.util.UUID;

public class GameWeb {
    private UUID id;
    private GameBoardWeb board;

    public GameWeb() {
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public GameBoardWeb getBoard() {
        return board;
    }

    public void setBoard(GameBoardWeb board) {
        this.board = board;
    }
}