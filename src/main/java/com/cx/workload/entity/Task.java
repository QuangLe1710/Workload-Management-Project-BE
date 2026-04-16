package com.cx.workload.entity;

import lombok.*;
import org.apache.ibatis.type.Alias;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Alias("Task")
public class Task extends Audit {

    private Long id;

    private Long projectId;

    private String code;

    private String title;

    private String shortDescription;

    private String requestType;

    private Long point;

    private Long employeeId;

    private Boolean isError;

    private String url;

    private LocalDateTime startDate;

    private LocalDateTime dueDate;

    private LocalDateTime completeDate;

    private Project project;

    private Employee employee;

}