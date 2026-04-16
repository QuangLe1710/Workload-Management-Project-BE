package com.cx.workload.service.impl;

import com.cx.workload.domain.dto.ProjectDto;
import com.cx.workload.domain.jira.dto.JiraIssueResponse;
import com.cx.workload.domain.jira.dto.JiraTaskData;
import com.cx.workload.entity.Project;
import com.cx.workload.service.JiraService;
import com.cx.workload.utils.jira.JiraApiClient;
import com.cx.workload.utils.jira.JiraDataMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class JiraServiceImpl implements JiraService {

    private final JiraApiClient jiraApiClient;
    private final JiraDataMapper jiraDataMapper;

    @Override
    public List<JiraTaskData> fetchJiraTasksByProject(String token, List<ProjectDto> project, List<Long> listEmployeeIds) {
        try {
            JiraIssueResponse response = jiraApiClient.fetchIssuesByProject(project, token, listEmployeeIds);

            if (response == null || response.getIssues() == null || response.getIssues().isEmpty()) {
                return Collections.emptyList();
            }

            List<JiraTaskData> taskDataList = jiraDataMapper.mapIssuesToTaskData(response.getIssues());

            log.info("Successfully fetched");

            return taskDataList;
        } catch (Exception e) {
            log.error("Error fetching issues from Jira", e);
            return Collections.emptyList();
        }
    }
}

