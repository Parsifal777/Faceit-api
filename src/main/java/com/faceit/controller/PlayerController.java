package com.faceit.controller;

import com.faceit.api.PlayerApi;
import com.faceit.dto.PlayerRequest;
import com.faceit.dto.PlayerResponse;
import com.faceit.service.PlayerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class PlayerController implements PlayerApi {

    private final PlayerService playerService;

    @Override
    public ResponseEntity<List<PlayerResponse>> getAllPlayers() {
        return ResponseEntity.ok(playerService.getAllPlayers());
    }

    @Override
    public ResponseEntity<PlayerResponse> getPlayerById(Integer id) {
        return ResponseEntity.ok(playerService.getPlayerById(id));
    }

    @Override
    public ResponseEntity<List<PlayerResponse>> getPlayersByTeam(Integer teamId) {
        return ResponseEntity.ok(playerService.getPlayersByTeam(teamId));
    }

    @Override
    public ResponseEntity<PlayerResponse> createPlayer(@Valid PlayerRequest request) {
        PlayerResponse response = playerService.createPlayer(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Override
    public ResponseEntity<PlayerResponse> movePlayerToTeam(Integer playerId, Integer newTeamId) {
        PlayerResponse response = playerService.updatePlayerTeam(playerId, newTeamId);
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<Void> deletePlayer(Integer id) {
        playerService.deletePlayer(id);
        return ResponseEntity.noContent().build();
    }
}
