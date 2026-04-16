package com.cx.workload.domain.jira.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonIgnoreProperties(ignoreUnknown = true)
public class JiraIssueFields {

    private String summary;

    private List<String> labels;

    private JiraUser assignee;

    private JiraProject project;

    private JiraStatus status;

    private String updated;

}

