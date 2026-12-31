package com.example.tictactoe.datasource.model;

public class GameBoardData {
    private final int[][] field;

    public GameBoardData(int[][]field){
        this.field =field;
    }
    public int[][] getField() {
        return field;
    }
}
