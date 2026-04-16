package com.cx.workload.service;

import com.cx.workload.controller.base.PageResponse;
import com.cx.workload.domain.dto.ProjectDto;
import com.cx.workload.domain.request.*;
import com.cx.workload.domain.response.GetAllProjectResponse;
import com.cx.workload.entity.Project;

public interface ProjectService {
    void createProject(ProjectCreateRequest request);

    ProjectDto getProjectById(Long id);

    PageResponse<GetAllProjectResponse> getAllProjects(GetAllProjectRequest request);

    void updateProject(Long id, ProjectUpdateRequest request);

    void deleteProject(Long id);

    void assignEmployees(Long id, AssignEmployeeOfProjectRequest request);
}
