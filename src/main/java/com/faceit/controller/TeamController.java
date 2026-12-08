package com.faceit.controller;

import com.faceit.api.TeamApi;
import com.faceit.dto.TeamRequest;
import com.faceit.dto.TeamResponse;
import com.faceit.dto.PlayerResponse;
import com.faceit.entity.Team;
import com.faceit.repository.TeamRepository;
import com.faceit.service.PlayerService;
import com.faceit.service.TeamService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequiredArgsConstructor
public class TeamController implements TeamApi {

    private final TeamRepository teamRepository;
    private final PlayerService playerService;
    private final TeamService teamService;

    // GET: получить все команды
    @Override
    public List<TeamResponse> getAllTeams() {
        return teamRepository.findAll().stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    // GET: получить команду по ID
    @Override
    public ResponseEntity<TeamResponse> getTeamById(@PathVariable Integer id) {
        return teamRepository.findById(id)
                .map(this::convertToResponse)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // GET: получить игроков команды
    @Override
    public ResponseEntity<List<PlayerResponse>> getTeamPlayers(@PathVariable Integer id) {
        return ResponseEntity.ok(playerService.getPlayersByTeam(id));
    }

    // POST: создать новую команду
    @Override
    public ResponseEntity<TeamResponse> createTeam(@RequestBody TeamRequest request) {
        // Проверяем, что имя не пустое
        if (request.name() == null || request.name().trim().isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        // Создаём новую команду
        Team team = new Team();
        team.setName(request.name());

        // Сохраняем в базу
        Team savedTeam = teamRepository.save(team);

        // Возвращаем ответ
        return ResponseEntity.status(HttpStatus.CREATED).body(convertToResponse(savedTeam));
    }

    // DELETE: удалить команду
    @Override
    public ResponseEntity<Void> deleteTeam(@PathVariable Integer id) {
        teamService.deleteTeam(id);
        return ResponseEntity.noContent().build();
    }

    // Вспомогательный метод: конвертация Entity → Response DTO
    private TeamResponse convertToResponse(Team team) {
        return new TeamResponse(team.getTeamId(), team.getName());
    }
}
