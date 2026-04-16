package com.cx.workload.service;

import com.cx.workload.controller.base.PageResponse;
import com.cx.workload.domain.request.GetAllTeamRequest;
import com.cx.workload.domain.request.TeamCreateRequest;
import com.cx.workload.domain.request.TeamUpdateRequest;
import com.cx.workload.domain.response.TeamResponse;

public interface TeamService {

    void createTeam(TeamCreateRequest request);

    TeamResponse getTeamById(Long id);

    PageResponse<TeamResponse> getAllTeams(GetAllTeamRequest request);

    void updateTeam(Long id, TeamUpdateRequest request);

    void deleteTeam(Long id);

}
