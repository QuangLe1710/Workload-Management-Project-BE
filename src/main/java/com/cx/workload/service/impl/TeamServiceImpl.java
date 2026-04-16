package com.cx.workload.service.impl;

import com.cx.workload.config.exception.InvalidException;
import com.cx.workload.config.exception.ResourceNotFoundException;
import com.cx.workload.controller.base.MessageUtils;
import com.cx.workload.controller.base.PageResponse;
import com.cx.workload.domain.request.GetAllTeamRequest;
import com.cx.workload.domain.request.TeamCreateRequest;
import com.cx.workload.domain.request.TeamUpdateRequest;
import com.cx.workload.domain.response.TeamResponse;
import com.cx.workload.entity.Team;
import com.cx.workload.entity.User;
import com.cx.workload.mapper.TeamMapper;
import com.cx.workload.mapper.UserMapper;
import com.cx.workload.service.TeamService;
import com.cx.workload.utils.PaginationUtils;
import com.cx.workload.utils.constants.MessageConstants;
import com.cx.workload.utils.enumm.RoleType;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class TeamServiceImpl implements TeamService {

    private final TeamMapper teamMapper;
    private final UserMapper userMapper;

    @Transactional
    @Override
    public void createTeam(TeamCreateRequest request) {
        // Validate unique code
        if (teamMapper.existsByCode(request.getCode(), null)) {
            throw new InvalidException(MessageConstants.TEAM.CODE_EXISTS);
        }

        // Validate leader: exists, has TEAM_LEADER role, not already leading another team
        if (request.getLeaderId() != null) {
            validateLeader(request.getLeaderId(), null);
        }

        Team team = new Team();
        team.setCode(request.getCode());
        team.setName(request.getName());
        team.setDescription(request.getDescription());
        team.setLeaderId(request.getLeaderId());
        team.preInsert();

        teamMapper.insert(team);
    }

    @Override
    public TeamResponse getTeamById(Long id) {
        return teamMapper.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        MessageConstants.TEAM.NOT_FOUND.code(),
                        MessageConstants.TEAM.NOT_FOUND.messageCode(),
                        new String[]{id.toString()}
                ));
    }

    @Override
    public PageResponse<TeamResponse> getAllTeams(GetAllTeamRequest request) {
        int totalElements = teamMapper.count(request);
        return new PageResponse<>(
                teamMapper.findAll(request),
                totalElements,
                PaginationUtils.calculateTotalPages(totalElements, request.getSize())
        );
    }

    @Transactional
    @Override
    public void updateTeam(Long id, TeamUpdateRequest request) {
        // Ensure team exists
        teamMapper.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        MessageConstants.TEAM.NOT_FOUND.code(),
                        MessageConstants.TEAM.NOT_FOUND.messageCode(),
                        new String[]{id.toString()}
                ));

        // Validate unique code (exclude current team)
        if (teamMapper.existsByCode(request.getCode(), id)) {
            throw new InvalidException(MessageConstants.TEAM.CODE_EXISTS);
        }

        // Validate leader: exists, has TEAM_LEADER role, not already leading another team
        if (request.getLeaderId() != null) {
            validateLeader(request.getLeaderId(), id);
        }

        Team team = new Team();
        team.setId(id);
        team.setCode(request.getCode());
        team.setName(request.getName());
        team.setDescription(request.getDescription());
        team.setLeaderId(request.getLeaderId());
        team.preUpdate();

        teamMapper.update(team);
    }

    @Transactional
    @Override
    public void deleteTeam(Long id) {
        TeamResponse team = teamMapper.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        MessageConstants.TEAM.NOT_FOUND.code(),
                        MessageConstants.TEAM.NOT_FOUND.messageCode(),
                        new String[]{id.toString()}
                ));

        // Check all linked data first, collect all errors before throwing
        List<String> errorDetails = new ArrayList<>();

        List<String> linkedProjects = teamMapper.findLinkedProjectCodes(id);
        if (!linkedProjects.isEmpty()) {
            String items = String.join(", ", linkedProjects);
            errorDetails.add(MessageUtils.getMessage(
                    MessageConstants.TEAM.LINKED_PROJECTS,
                    new Object[]{team.getName(), linkedProjects.size(), items}
            ));
        }

        List<String> linkedEmployees = teamMapper.findLinkedEmployeeIds(id);
        if (!linkedEmployees.isEmpty()) {
            String items = String.join(", ", linkedEmployees);
            errorDetails.add(MessageUtils.getMessage(
                    MessageConstants.TEAM.LINKED_EMPLOYEES,
                    new Object[]{team.getName(), linkedEmployees.size(), items}
            ));
        }

        List<String> linkedUsers = teamMapper.findLinkedUsernames(id);
        if (!linkedUsers.isEmpty()) {
            String items = String.join(", ", linkedUsers);
            errorDetails.add(MessageUtils.getMessage(
                    MessageConstants.TEAM.LINKED_USERS,
                    new Object[]{team.getName(), linkedUsers.size(), items}
            ));
        }

        if (!errorDetails.isEmpty()) {
            int totalLinked = linkedProjects.size() + linkedEmployees.size() + linkedUsers.size();

            Map<String, Object> data = new HashMap<>();
            data.put("errorDetails", errorDetails);
            data.put("successDetails", List.of());

            InvalidException ex = new InvalidException(
                    MessageConstants.TEAM.HAS_LINKED_DATA.code(),
                    MessageConstants.TEAM.HAS_LINKED_DATA.messageCode(),
                    new String[]{team.getName(), String.valueOf(totalLinked)}
            );
            ex.setErrorData(data);
            throw ex;
        }

        teamMapper.deleteById(id);
    }

    /**
     * Validates a user before assigning them as team leader:
     * 1. User must exist.
     * 2. User must have the TEAM_LEADER role.
     * 3. User must not already be leading a DIFFERENT team.
     *
     * @param leaderId     the user ID to be assigned as leader
     * @param targetTeamId the team being created/updated (null for create)
     */
    private void validateLeader(Long leaderId, Long targetTeamId) {
        // 1. User must exist
        User leader = userMapper.findById(leaderId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        MessageConstants.TEAM.LEADER_NOT_FOUND.code(),
                        MessageConstants.TEAM.LEADER_NOT_FOUND.messageCode(),
                        new String[]{leaderId.toString()}
                ));

        // 2. User must have TEAM_LEADER role
        if (leader.getRole() == null ||
                !RoleType.TEAM_LEADER.getCode().equals(leader.getRole().getCode())) {
            throw new InvalidException(
                    MessageConstants.TEAM.LEADER_NOT_TEAM_LEADER_ROLE.code(),
                    MessageConstants.TEAM.LEADER_NOT_TEAM_LEADER_ROLE.messageCode(),
                    new String[]{leader.getUsername()}
            );
        }

        // 3. User must not already be leading a different team
        teamMapper.findLeadingTeamByUserId(leaderId).ifPresent(leadingTeam -> {
            boolean isLeadingTheSameTeam = leadingTeam.getId().equals(targetTeamId);
            if (!isLeadingTheSameTeam) {
                throw new InvalidException(
                        MessageConstants.TEAM.LEADER_ALREADY_LEADS.code(),
                        MessageConstants.TEAM.LEADER_ALREADY_LEADS.messageCode(),
                        new String[]{leaderId.toString(), leadingTeam.getName()}
                );
            }
        });
    }

}
