package com.example.tictactoe.datasource.storage;

import com.example.tictactoe.datasource.model.GameData;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class GameStorage {
    private final Map<UUID, GameData> games = new ConcurrentHashMap<>();

    public void put(UUID id, GameData game){
        games.put(id, game);
    }
    public GameData get(UUID id){
        return games.get(id);
    }
}
