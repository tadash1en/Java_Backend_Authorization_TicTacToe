package com.example.tictactoe.datasource.repository;

import com.example.tictactoe.datasource.mapper.DataMapper;
import com.example.tictactoe.datasource.model.GameData;
import com.example.tictactoe.datasource.storage.GameStorage;
import com.example.tictactoe.domain.model.Game;

import java.util.UUID;

public class GameRepositoryImpl implements GameRepository {

    private final GameStorage storage;
    private final DataMapper mapper;

    public GameRepositoryImpl(GameStorage storage, DataMapper mapper) {
        this.storage = storage;
        this.mapper = mapper;
    }

    @Override
    public void save(Game game) {
        storage.put(game.getId(), mapper.toData(game));
    }

    @Override
    public Game get(UUID id) {
        GameData data = storage.get(id);
        return data == null ? null : mapper.toDomain(data);
    }
}
