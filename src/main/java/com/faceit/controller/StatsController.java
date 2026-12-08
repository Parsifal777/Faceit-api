package com.faceit.controller;

import com.faceit.api.StatsApi;
import com.faceit.dto.PlayerStatsResponse;
import com.faceit.dto.TeamStatsResponse;
import com.faceit.service.StatsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class StatsController implements StatsApi {

    private final StatsService statsService;

    @Override
    public ResponseEntity<List<TeamStatsResponse>> getAllTeamStats() {
        return ResponseEntity.ok(statsService.getAllTeamStats());
    }

    @Override
    public ResponseEntity<TeamStatsResponse> getTeamStats(Integer teamId) {
        return ResponseEntity.ok(statsService.getTeamStats(teamId));
    }

    @Override
    public ResponseEntity<List<PlayerStatsResponse>> getAllPlayerStats() {
        return ResponseEntity.ok(statsService.getAllPlayerStats());
    }

    @Override
    public ResponseEntity<PlayerStatsResponse> getPlayerStats(Integer playerId) {
        return ResponseEntity.ok(statsService.getPlayerStats(playerId));
    }
}
