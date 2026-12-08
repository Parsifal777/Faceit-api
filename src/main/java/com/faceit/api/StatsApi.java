package com.faceit.api;

import com.faceit.dto.PlayerStatsResponse;
import com.faceit.dto.TeamStatsResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@RequestMapping(StatsApi.BASE_URL)
public interface StatsApi {

    String BASE_URL = "/api/stats";

    @GetMapping("/teams")
    ResponseEntity<List<TeamStatsResponse>> getAllTeamStats();

    @GetMapping("/teams/{teamId}")
    ResponseEntity<TeamStatsResponse> getTeamStats(@PathVariable Integer teamId);

    @GetMapping("/players")
    ResponseEntity<List<PlayerStatsResponse>> getAllPlayerStats();

    @GetMapping("/players/{playerId}")
    ResponseEntity<PlayerStatsResponse> getPlayerStats(@PathVariable Integer playerId);
}