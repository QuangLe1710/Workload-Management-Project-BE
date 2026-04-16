package com.cx.workload.domain.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class WorkloadReportItemDTO {

    private Long teamId;
    private String teamCode;
    private String teamName;

    private Long projectId;
    private String projectCode;
    private String projectName;
    private String projectTeam;

    private Long positionId;
    private String positionCode;
    private String positionName;
    
    private String employeeId;
    private String employeeName;
    private String employeeStatus;
    private String projectRole;
    private String workingScope;
    private String status;
    
    private Long c1;
    private Long c2;
    private Long c3;
    private Long c4;
    private Long c5;

}
