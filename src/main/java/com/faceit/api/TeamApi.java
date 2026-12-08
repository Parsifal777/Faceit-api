package com.faceit.api;

import com.faceit.dto.PlayerResponse;
import com.faceit.dto.TeamRequest;
import com.faceit.dto.TeamResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@RequestMapping(TeamApi.BASE_URL)
public interface TeamApi {

    String BASE_URL = "/api/teams";

    @GetMapping
    List<TeamResponse> getAllTeams();

    @GetMapping("/{id}")
    ResponseEntity<TeamResponse> getTeamById(@PathVariable Integer id);

    @GetMapping("/{id}/players")
    ResponseEntity<List<PlayerResponse>> getTeamPlayers(@PathVariable Integer id);

    @PostMapping
    ResponseEntity<TeamResponse> createTeam(@RequestBody TeamRequest request);

    @DeleteMapping("/{id}")
    ResponseEntity<Void> deleteTeam(@PathVariable Integer id);
}