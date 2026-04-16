package com.cx.workload.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProjectWorkloadDto {

    private Long projectId;

    private String projectName;

    private Integer c1;

    private Integer c2;

    private Integer c3;

    private Integer c4;

    private Integer c5;

    private Integer totalPoint;

    private Integer totalTasks;

}
