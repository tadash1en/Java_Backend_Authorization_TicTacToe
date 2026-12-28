package com.example.tictactoe.domain.model;

public class GameBoard {
    private final int[][] field;

    public GameBoard(int[][]field){
        this.field =field;
    }
    public int[][] getField() {
        return field;
    }
}
