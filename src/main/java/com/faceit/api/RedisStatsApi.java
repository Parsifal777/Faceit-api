package com.faceit.api;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Map;

@RequestMapping(RedisStatsApi.BASE_URL)
public interface RedisStatsApi {

    String BASE_URL = "/api/redis-stats";

    @GetMapping("/team/{teamId}")
    ResponseEntity<Map<String, Object>> getTeamStats(@PathVariable Integer teamId);

    @GetMapping("/player/{playerId}")
    ResponseEntity<Map<String, Object>> getPlayerStats(@PathVariable Integer playerId);

    @DeleteMapping("/team/{teamId}")
    ResponseEntity<Void> clearTeamStats(@PathVariable Integer teamId);

    @DeleteMapping("/player/{playerId}")
    ResponseEntity<Void> clearPlayerStats(@PathVariable Integer playerId);
}