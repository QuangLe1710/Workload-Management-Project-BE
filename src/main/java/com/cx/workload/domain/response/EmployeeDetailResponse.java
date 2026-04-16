package com.cx.workload.domain.response;

import com.cx.workload.domain.dto.ProjectWorkloadDto;
import lombok.*;

import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeDetailResponse {

    private Long id;

    private String fullName;

    private String employeeId;

    private String positionName;

    private Long teamId;

    private String teamName;

    private List<ProjectWorkloadDto> projects;

    private Integer totalPeriodPoints;

}
