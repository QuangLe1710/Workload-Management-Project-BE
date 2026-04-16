package com.cx.workload.domain.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class TaskDto {

    private Long id;

    private String projectId;

    private String code;

    private String title;

    private Long point;

    private Long employeeId;

    private LocalDateTime completeDate;

    private String projectName;

    private String projectCode;

    private String employeeName;

}
