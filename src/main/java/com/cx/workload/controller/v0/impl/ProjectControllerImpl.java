package com.cx.workload.controller.v0.impl;

import com.cx.workload.controller.base.MessageUtils;
import com.cx.workload.controller.base.ResponseHeader;
import com.cx.workload.controller.base.ResponseUtils;
import com.cx.workload.controller.v0.ProjectController;
import com.cx.workload.domain.request.*;
import com.cx.workload.service.ProjectService;
import com.cx.workload.utils.SecurityUtils;
import com.cx.workload.utils.constants.MessageConstants;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class ProjectControllerImpl implements ProjectController {
    private final ProjectService projectService;
    private final ResponseHeader headers;


    @Override
    public ResponseEntity<?> createProject(ProjectCreateRequest request) {
        if (SecurityUtils.isTeamLeader()) {
            request.setTeamId(SecurityUtils.getCurrentTeamId());
        }
        projectService.createProject(request);
        String message = MessageUtils.getMessage(MessageConstants.Project.SUCCESS_CREATE);
        return ResponseUtils.ok(new HttpHeaders(), message);
    }

    @Override
    public ResponseEntity<?> getProject(Long id) {
        return ResponseUtils.ok(headers.getHeader(), projectService.getProjectById(id));
    }

    @Override
    public ResponseEntity<?> getAllProjects(GetAllProjectRequest request) {
        if(!request.getIsPaging()){
            request.setSize(null);
            request.setPage(null);
        }

        if (!SecurityUtils.isAdmin()) {
            request.setTeamIdByToken(SecurityUtils.getCurrentTeamId());
        }

        if(!request.getIsPaging())
            request.setTeamIdByToken(null);
        return ResponseUtils.ok(headers.getHeader(), projectService.getAllProjects(request));
    }

    @Override
    public ResponseEntity<?> updateProject(Long id, ProjectUpdateRequest request) {
        if (SecurityUtils.isTeamLeader()) {
            request.setTeamId(SecurityUtils.getCurrentTeamId());
        }
        projectService.updateProject(id, request);
        String message = MessageUtils.getMessage(MessageConstants.Project.SUCCESS_UPDATE);
        return ResponseUtils.ok(new HttpHeaders(), message);
    }

    @Override
    public ResponseEntity<?> deleteProject(Long id) {
        projectService.deleteProject(id);
        String message = MessageUtils.getMessage(MessageConstants.Project.SUCCESS_DELETE);
        return ResponseUtils.ok(new HttpHeaders(), message);
    }

    @Override
    public ResponseEntity<?> assignEmployees(Long id, AssignEmployeeOfProjectRequest request) {
        projectService.assignEmployees(id, request);
        String message = MessageUtils.getMessage(MessageConstants.Project.SUCCESS_ASSIGN);
        return ResponseUtils.ok(new HttpHeaders(), message);
    }
}
