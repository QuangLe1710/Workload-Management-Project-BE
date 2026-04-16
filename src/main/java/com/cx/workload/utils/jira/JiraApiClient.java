package com.cx.workload.utils.jira;

import com.cx.workload.domain.dto.ProjectDto;
import com.cx.workload.domain.jira.dto.JiraIssueResponse;
import lombok.extern.slf4j.Slf4j;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;
import java.util.Arrays;
import java.util.Set;
import java.util.Objects;
import java.util.stream.Collectors;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * Jira API Client - Handles communication with Jira REST API
 */
@Component
@Slf4j
@RequiredArgsConstructor
public class JiraApiClient {

    private static final String SEARCH_ENDPOINT = "/search";

    @Value("${workload.jira.api-base-url}")
    private String jiraApiBaseUrl;

    private final RestTemplate restTemplate;

    public JiraIssueResponse fetchIssuesByProject(List<ProjectDto> project, String token, List<Long> employeeIds) {
        try {
            // Try to fetch valid projects from Jira to filter out invalid project keys
            Set<String> validKeys = fetchValidProjectKeys(token);

            String projectCodes = project.stream()
                    .map(ProjectDto::getKey)
                    .filter(key -> key != null && !key.trim().isEmpty() && (validKeys != null && validKeys.contains(key)))
                    .map(this::quoteJql)
                    .collect(Collectors.joining(","));

            if (projectCodes.isEmpty()) {
                log.info("No valid project keys found after Jira validation; aborting fetch.");
                return null;
            }

            String jql = String.format("project IN (%s)", projectCodes);

            if (employeeIds != null && !employeeIds.isEmpty()) {
                String assignees = employeeIds.stream()
                        .map(String::valueOf)
                        .map(this::quoteJql)
                        .collect(Collectors.joining(","));
                jql = jql + " AND assignee IN (" + assignees + ")";
            }

            String url = buildSearchUrl(jql);

            HttpHeaders headers = buildHeaders(token);
            HttpEntity<Void> entity = new HttpEntity<>(headers);

            log.info("Fetching Jira issues from URL: {}", url);
            ResponseEntity<JiraIssueResponse> response = restTemplate.exchange(
                    url,
                    HttpMethod.GET,
                    entity,
                    JiraIssueResponse.class
            );

            if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
                log.info("Successfully fetched {} issues from Jira", response.getBody().getTotal());
                return response.getBody();
            } else {
                log.error("Failed to fetch issues from Jira. Status: {}", response.getStatusCode());
                return null;
            }
        } catch (RestClientException e) {
            log.warn("Error calling Jira API: " +  e.getMessage());
            return null;
        }
    }

    private String buildSearchUrl(String jql) {
        return UriComponentsBuilder.fromUriString(jiraApiBaseUrl + SEARCH_ENDPOINT)
                .queryParam("jql", jql)
                .queryParam("fields", "summary,status,labels,reporter,assignee,project,updated")
                .queryParam("expand", "changelog")
                .build()
                .toUriString();
    }

    private HttpHeaders buildHeaders(String token) {
        HttpHeaders headers = new HttpHeaders();

        headers.set("Authorization", "Bearer " + token);
        headers.set("Accept", "application/json");
        headers.set("Content-Type", "application/json");
        return headers;
    }

    /**
     * Calls Jira /project to get the set of all valid project keys the token can access.
     * Returns null if the call fails so that callers skip filtering instead of blocking.
     */
    private Set<String> fetchValidProjectKeys(String token) {
        try {
            String projectsUrl = jiraApiBaseUrl + "/project";
            HttpEntity<Void> projectsEntity = new HttpEntity<>(buildHeaders(token));
            ResponseEntity<JiraProject[]> projectsResp = restTemplate.exchange(
                    projectsUrl, HttpMethod.GET, projectsEntity, JiraProject[].class);
            if (projectsResp.getStatusCode().is2xxSuccessful() && projectsResp.getBody() != null) {
                return Arrays.stream(projectsResp.getBody())
                        .filter(Objects::nonNull)
                        .map(JiraProject::getKey)
                        .filter(Objects::nonNull)
                        .collect(Collectors.toSet());
            }
        } catch (Exception e) {
            log.warn("Failed to fetch Jira projects for key validation, continuing without filtering");
        }
        return null;
    }

    private String quoteJql(String s) {
        if (s == null) return "\"\"";
        // escape existing double quotes in token
        String escaped = s.replace("\"", "\\\"");
        return "\"" + escaped + "\"";
    }

    // Small DTO to deserialize Jira project list responses (we only need key)
    @JsonIgnoreProperties(ignoreUnknown = true)
    @SuppressWarnings("unused")
    private static class JiraProject {
        private String key;

        public String getKey() {
            return key;
        }

        public void setKey(String key) {
            this.key = key;
        }
    }
}
