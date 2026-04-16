package com.cx.workload.service.impl;

import com.cx.workload.domain.dto.ProjectDto;
import com.cx.workload.domain.jira.dto.JiraHistory;
import com.cx.workload.domain.jira.dto.JiraHistoryItem;
import com.cx.workload.domain.jira.dto.JiraTaskData;
import com.cx.workload.domain.request.GetAllEmployeeRequest;
import com.cx.workload.domain.request.GetAllTaskRequest;
import com.cx.workload.entity.Employee;
import com.cx.workload.entity.MasterSetting;
import com.cx.workload.entity.Task;
import com.cx.workload.mapper.EmployeeMapper;
import com.cx.workload.mapper.MasterSettingMapper;
import com.cx.workload.mapper.ProjectMapper;
import com.cx.workload.mapper.WorkloadImportMapper;
import com.cx.workload.service.JiraService;
import com.cx.workload.service.JiraTaskCrawlService;
import com.cx.workload.service.WorkloadImportService;
import com.cx.workload.utils.DatetimeUtils;
import com.cx.workload.utils.NumberUtils;
import com.cx.workload.utils.constants.MasterSettingConstants;
import com.cx.workload.utils.jira.JiraLabelValidator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class JiraTaskCrawlServiceImpl implements JiraTaskCrawlService {

    private final JiraService jiraService;
    private final ProjectMapper projectMapper;
    private final EmployeeMapper employeeMapper;
    private final MasterSettingMapper masterSettingMapper;
    private final WorkloadImportService workloadImportService;
    @Value("${workload.jira.web-base-url}")
    private String jiraWebBaseUrl;

    private static final String DONE_STATUS = "Done";


    @Override
    @Transactional
    public void executeCrawling() {
        var projects = projectMapper.findAllWithEmployee();
        var projectMap = new HashMap<String, List<ProjectDto>>();
        var filterTask = new GetAllTaskRequest();
        filterTask.setPage(0);
        filterTask.setSize(0);
        List<Task> taskBatch = new ArrayList<>();
        String randomCode = UUID.randomUUID().toString();

        for (var p : projects) {
            if (p.getToken() != null && !p.getToken().isEmpty()) {
                projectMap.computeIfAbsent(p.getToken(), k -> new ArrayList<>()).add(p);
            }else{
                projectMap.computeIfAbsent(randomCode + p.getTeamId(), k -> new ArrayList<>()).add(p);
            }
        }

        var filerEmployee = new GetAllEmployeeRequest();
        filerEmployee.setIsPaging(false);
        var listEmployeeIds = employeeMapper.findAll(filerEmployee).stream().map(Employee::getId).toList();

        var masterSettings = masterSettingMapper.findByGroupCode(MasterSettingConstants.GroupCode.DEFAULT_JIRA_TOKEN, null);

        for (Map.Entry<String, List<ProjectDto>> entry : projectMap.entrySet()) {
            String token = entry.getKey();

            if (token.contains(randomCode)) {
                String teamIdStr = token.replace(randomCode, "");
                token = masterSettings.stream()
                        .filter(ms -> teamIdStr.equals(ms.getCode()))
                        .findFirst()
                        .map(MasterSetting::getValue)
                        .orElse("");
            }

            List<ProjectDto> value = entry.getValue();
            try {

                log.info("Start crawl jira");

                List<JiraTaskData> tasks = jiraService.fetchJiraTasksByProject(token, value, listEmployeeIds);

                log.info("End crawl jira");

                processTasks(tasks, projects, taskBatch);
            } catch (Exception e) {
                log.error("Error during Jira task crawling: ", e);
            }
        }

        workloadImportService.insertTasksWithCutoffDate(taskBatch);
    }

    @Override
    public void processTasks(List<JiraTaskData> tasks, List<ProjectDto> projects, List<Task> taskBatch) {
        // Execute entire per-task DB logic inside one batch session to minimize roundtrips.
        for (JiraTaskData task : tasks) {
            var projectCode = task.getProjectKey();
            var assigneeId = task.getAssigneeName();

            Long projectId = projects.stream()
                    .filter(p -> projectCode != null && projectCode.equals(p.getKey()))
                    .filter(p -> p.getEmployee() != null &&
                            p.getEmployee().stream()
                                    .anyMatch(e -> e.getEmployeeId() != null &&
                                            e.getEmployeeId().equals(assigneeId)))
                    .map(ProjectDto::getId)
                    .findFirst()
                    .orElse(null);

            if (projectId == null) continue;

            var completedTime = getCompletedTime(task);
            if (completedTime == null) continue;

            boolean taskError = false;
            var taskPoint = JiraLabelValidator.getValidLabel(task.getLabels());
            if (taskPoint == null) {
                taskError = true;
            }
            Long employeeId = NumberUtils.parseLongSafe(task.getAssigneeName());

            Task taskAdd = Task.builder()
                    .projectId(projectId)
                    .code(task.getIssueKey())
                    .title(task.getSummary())
                    .point(taskPoint)
                    .employeeId(employeeId)
                    .completeDate(DatetimeUtils.parseToLocalDateTime(completedTime))
                    .url(jiraWebBaseUrl + "/" + task.getIssueKey())
                    .isError(taskError)
                    .build();
            taskAdd.preInsert();
            taskBatch.add(taskAdd);
        }
    }

    // Helper: determine whether the task's last status-change history item has toString == DONE_STATUS
    private String getCompletedTime(JiraTaskData task) {
        if (task == null) return null;

        List<JiraHistory> histories = task.getHistories();
        if (histories == null || histories.isEmpty()) return null;


        JiraHistory lastStatusHistory = null;
        for (int i = histories.size() - 1; i >= 0; i--) {
            JiraHistory h = histories.get(i);
            if (h != null && h.getItems() != null && !h.getItems().isEmpty()) {
                lastStatusHistory = h;
                break;
            }
        }

        if (lastStatusHistory == null) return null;


        List<JiraHistoryItem> items = lastStatusHistory.getItems();
        JiraHistoryItem lastItem = items.getLast();
        String lastToString = lastItem == null ? null : lastItem.getToString();

        if (lastToString == null) return null;

        if (!DONE_STATUS.equalsIgnoreCase(lastToString.trim())) return null;

        return lastStatusHistory.getCreated();
    }
}
