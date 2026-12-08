package com.faceit.api;

import com.faceit.dto.PlayerRequest;
import com.faceit.dto.PlayerResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@RequestMapping(PlayerApi.BASE_URL)
public interface PlayerApi {

    String BASE_URL = "/api/players";

    @GetMapping
    ResponseEntity<List<PlayerResponse>> getAllPlayers();

    @GetMapping("/{id}")
    ResponseEntity<PlayerResponse> getPlayerById(@PathVariable Integer id);

    @GetMapping("/team/{teamId}")
    ResponseEntity<List<PlayerResponse>> getPlayersByTeam(@PathVariable Integer teamId);

    @PostMapping
    ResponseEntity<PlayerResponse> createPlayer(@Valid @RequestBody PlayerRequest request);

    @PutMapping("/{playerId}/team/{newTeamId}")
    ResponseEntity<PlayerResponse> movePlayerToTeam(@PathVariable Integer playerId,
                                                    @PathVariable Integer newTeamId);

    @DeleteMapping("/{id}")
    ResponseEntity<Void> deletePlayer(@PathVariable Integer id);
}