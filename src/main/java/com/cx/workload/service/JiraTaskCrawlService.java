package com.cx.workload.service;

import com.cx.workload.domain.dto.ProjectDto;
import com.cx.workload.domain.jira.dto.JiraTaskData;
import com.cx.workload.entity.Task;

import java.util.List;

public interface JiraTaskCrawlService {

    void executeCrawling();

    void processTasks(List<JiraTaskData> tasks, List<ProjectDto> projects, List<Task> taskBatch);

}
