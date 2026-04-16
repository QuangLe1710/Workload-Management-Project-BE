package com.cx.workload.controller.v0.impl;

import com.cx.workload.controller.base.MessageUtils;
import com.cx.workload.controller.base.ResponseHeader;
import com.cx.workload.controller.base.ResponseUtils;
import com.cx.workload.controller.v0.TeamController;
import com.cx.workload.domain.request.GetAllTeamRequest;
import com.cx.workload.domain.request.TeamCreateRequest;
import com.cx.workload.domain.request.TeamUpdateRequest;
import com.cx.workload.service.TeamService;
import com.cx.workload.utils.constants.MessageConstants;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class TeamControllerImpl implements TeamController {

    private final TeamService teamService;
    private final ResponseHeader headers;

    @Override
    public ResponseEntity<?> createTeam(TeamCreateRequest request) {
        teamService.createTeam(request);
        String message = MessageUtils.getMessage(MessageConstants.TEAM.SUCCESS_CREATE);
        return ResponseUtils.ok(headers.getHeader(), message);
    }

    @Override
    public ResponseEntity<?> getTeamById(Long id) {
        var team = teamService.getTeamById(id);
        String message = MessageUtils.getMessage(
                MessageConstants.TEAM.SUCCESS_GET,
                new Object[]{id}
        );
        return ResponseUtils.ok(headers.getHeader(), message, team);
    }

    @Override
    public ResponseEntity<?> getAllTeams(GetAllTeamRequest request) {
        return ResponseUtils.ok(headers.getHeader(), teamService.getAllTeams(request));
    }

    @Override
    public ResponseEntity<?> updateTeam(Long id, TeamUpdateRequest request) {
        teamService.updateTeam(id, request);
        String message = MessageUtils.getMessage(
                MessageConstants.TEAM.SUCCESS_UPDATE,
                new Object[]{id}
        );
        return ResponseUtils.ok(headers.getHeader(), message);
    }

    @Override
    public ResponseEntity<?> deleteTeam(Long id) {
        teamService.deleteTeam(id);
        String message = MessageUtils.getMessage(
                MessageConstants.TEAM.SUCCESS_DELETE,
                new Object[]{id}
        );
        return ResponseUtils.ok(headers.getHeader(), message);
    }

}
