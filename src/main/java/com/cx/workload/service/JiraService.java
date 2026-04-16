package com.cx.workload.service;

import com.cx.workload.domain.dto.ProjectDto;
import com.cx.workload.domain.jira.dto.JiraTaskData;
import com.cx.workload.entity.Project;

import java.util.List;

public interface JiraService {

    List<JiraTaskData> fetchJiraTasksByProject(String token, List<ProjectDto> project, List<Long> listEmployeeIds);

}
