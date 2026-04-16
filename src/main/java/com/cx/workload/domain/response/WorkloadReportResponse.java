package com.cx.workload.domain.response;

import lombok.*;

import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WorkloadReportResponse {

    private String teamCode;

    private String teamName;

    private List<ProjectWorkloadDetail> projects;

    @Getter
    @Setter
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ProjectWorkloadDetail {

        private Long projectId;

        private String projectCode;

        private String projectName;

        private String projectTeam;

        private List<PositionWorkloadDetail> positions;

    }

    @Getter
    @Setter
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class PositionWorkloadDetail {

        private Long positionId;

        private String positionCode;

        private String positionName;

        private List<EmployeeWorkloadDetail> employees;

    }

    @Getter
    @Setter
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class EmployeeWorkloadDetail {

        private String employeeName;

        private String employeeId;       // masked, dùng cho API response

        @JsonIgnore
        private String rawEmployeeId;    // raw, dùng cho export Excel

        private String employeeStatus;

        private String projectRole;

        private String workingScope;

        private String status;

        private Long c1; // point = 1

        private Long c2; // point = 2

        private Long c3; // point = 3

        private Long c4; // point = 4

        private Long c5; // point = 5

        private Long performanceScore;

        private String performanceScoreColor;
        
    }

}
