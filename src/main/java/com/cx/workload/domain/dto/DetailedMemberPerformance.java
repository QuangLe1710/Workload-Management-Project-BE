package com.cx.workload.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DetailedMemberPerformance {

    private String fullName;

    private String employeeId;

    private String positionName;

    private String teamName;

    private Long totalPoint;

}
