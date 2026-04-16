package com.cx.workload.domain.response;

import com.cx.workload.entity.Position;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
public class EmployeeResponse {

    private Long id;

    private String employeeId;

    private String fullName;

    private Long positionId;

    private String positionCode;

    private String positionName;

    private Long teamId;

    private String teamCode;

    private String teamName;

    private String teamDescription;

}
