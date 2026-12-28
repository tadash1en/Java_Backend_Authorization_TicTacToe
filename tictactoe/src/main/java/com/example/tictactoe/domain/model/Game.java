package com.example.tictactoe.domain.model;

import java.util.UUID;

public class Game {
    private final UUID id;
    private final GameBoard board;

    public Game(UUID id, GameBoard board){
        this.id =id;
        this.board =board;
    }
    public UUID getId(){
        return id;
    }
    public GameBoard getBoard(){
        return board;
    }
}
