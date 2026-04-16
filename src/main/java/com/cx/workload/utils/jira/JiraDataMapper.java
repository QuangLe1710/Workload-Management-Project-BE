package com.cx.workload.utils.jira;

import com.cx.workload.domain.jira.dto.JiraIssue;
import com.cx.workload.domain.jira.dto.JiraTaskData;
import com.cx.workload.domain.jira.dto.JiraHistory;
import com.cx.workload.domain.jira.dto.JiraHistoryItem;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Jira Data Mapper - Extracts and transforms Jira issue data
 * Converts JiraIssue objects into JiraTaskData with required fields only
 */
@Component
@Slf4j
public class JiraDataMapper {


    /**
     * Map JiraIssue to JiraTaskData (extract only needed fields)
     *
     * @param issue Jira issue from API response
     * @return JiraTaskData with extracted fields
     */
    public JiraTaskData mapIssueToTaskData(JiraIssue issue) {
        try {
            if (issue == null || issue.getFields() == null) {
                log.warn("Issue or fields is null, skipping mapping");
                return null;
            }

            return JiraTaskData.builder()
                    .issueKey(issue.getKey())
                    .projectKey(extractProjectKey(issue))
                    .summary(issue.getFields().getSummary())
                    .labels(issue.getFields().getLabels())
                    .assigneeName(extractAssigneeName(issue))
                    .assigneeDisplayName(extractAssigneeDisplayName(issue))
                    .status(issue.getFields().getStatus())
                    .updated(issue.getFields().getUpdated())
                    .histories(extractHistories(issue))
                    .build();
        } catch (Exception e) {
            log.error("Error mapping issue {} to TaskData: ", issue.getKey(), e);
            return null;
        }
    }

    /**
     * Map multiple JiraIssue objects to JiraTaskData list
     *
     * @param issues List of Jira issues
     * @return List of JiraTaskData
     */
    public List<JiraTaskData> mapIssuesToTaskData(List<JiraIssue> issues) {
        List<JiraTaskData> taskDataList = new ArrayList<>();

        if (issues == null || issues.isEmpty()) {
            log.warn("No issues to map");
            return taskDataList;
        }

        for (JiraIssue issue : issues) {
            JiraTaskData taskData = mapIssueToTaskData(issue);
            if (taskData != null) {
                taskDataList.add(taskData);
            }
        }

        log.info("Successfully mapped {} out of {} issues", taskDataList.size(), issues.size());
        return taskDataList;
    }

    /**
     * Extract project key from issue
     */
    private String extractProjectKey(JiraIssue issue) {
        return Optional.ofNullable(issue.getFields())
                .flatMap(fields -> Optional.ofNullable(fields.getProject()))
                .map(project -> project.getKey())
                .orElse(null);
    }

    /**
     * Extract assignee name (e.g., "63200718")
     */
    private String extractAssigneeName(JiraIssue issue) {
        return Optional.ofNullable(issue.getFields())
                .flatMap(fields -> Optional.ofNullable(fields.getAssignee()))
                .map(assignee -> assignee.getName())
                .orElse(null);
    }

    /**
     * Extract assignee display name (e.g., "PHAN THANH DAT Assistant/(Part) Sales & CS")
     */
    private String extractAssigneeDisplayName(JiraIssue issue) {
        return Optional.ofNullable(issue.getFields())
                .flatMap(fields -> Optional.ofNullable(fields.getAssignee()))
                .map(assignee -> assignee.getDisplayName())
                .orElse(null);
    }

    /**
     * Extract history items from changelog, filtering only status field changes
     */
    private List<JiraHistory> extractHistories(JiraIssue issue) {
        return Optional.ofNullable(issue.getChangelog())
                .flatMap(changelog -> Optional.ofNullable(changelog.getHistories()))
                .map(histories -> filterHistoriesByStatusField(histories))
                .orElse(new ArrayList<>());
    }

    /**
     * Filter history items to only include those with field='status'
     * This keeps the history object intact but filters its items
     */
    private List<JiraHistory> filterHistoriesByStatusField(List<JiraHistory> histories) {
        List<JiraHistory> filteredHistories = new ArrayList<>();

        for (JiraHistory history : histories) {
            if (history.getItems() != null && !history.getItems().isEmpty()) {
                // Filter items to only include status changes
                List<JiraHistoryItem> statusItems = history.getItems().stream()
                        .filter(item -> item != null && "status".equals(item.getField()))
                        .collect(Collectors.toList());

                // If there are status items, add the history with filtered items
                if (!statusItems.isEmpty()) {
                    JiraHistory filteredHistory = JiraHistory.builder()
                            .id(history.getId())
                            .author(history.getAuthor())
                            .created(history.getCreated())
                            .items(statusItems)
                            .build();
                    filteredHistories.add(filteredHistory);
                }
            }
        }

        return filteredHistories;
    }
}

