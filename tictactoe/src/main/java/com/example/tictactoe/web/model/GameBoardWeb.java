package com.example.tictactoe.web.model;

public class GameBoardWeb {
    private int[][] field;
    public GameBoardWeb(){
    }
    public int[][] getField() {
        return field;
    }
    public void setField(int[][] field) {
        this.field = field;
    }
}
