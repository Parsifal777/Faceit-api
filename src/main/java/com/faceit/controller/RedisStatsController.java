package com.faceit.controller;

import com.faceit.api.RedisStatsApi;
import com.faceit.service.RedisStatsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequiredArgsConstructor
public class RedisStatsController implements RedisStatsApi {

    private final RedisStatsService redisStatsService;

    @Override
    public ResponseEntity<Map<String, Object>> getTeamStats(Integer teamId) {
        return ResponseEntity.ok(redisStatsService.getAllTeamStats(teamId));
    }

    @Override
    public ResponseEntity<Map<String, Object>> getPlayerStats(Integer playerId) {
        return ResponseEntity.ok(redisStatsService.getAllPlayerStats(playerId));
    }

    @Override
    public ResponseEntity<Void> clearTeamStats(Integer teamId) {
        redisStatsService.clearTeamStats(teamId);
        return ResponseEntity.noContent().build();
    }

    @Override
    public ResponseEntity<Void> clearPlayerStats(Integer playerId) {
        redisStatsService.clearPlayerStats(playerId);
        return ResponseEntity.noContent().build();
    }
}
