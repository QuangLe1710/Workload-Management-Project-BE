package com.cx.workload.domain.jira.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JiraTaskData {

    private String issueKey;

    private String projectKey;

    private String summary;

    private List<String> labels;

    private String assigneeName;

    private String assigneeDisplayName;

    private JiraStatus status;

    private String updated;

    private List<JiraHistory> histories;

}

