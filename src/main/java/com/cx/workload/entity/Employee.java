package com.cx.workload.entity;

import lombok.*;
import org.apache.ibatis.type.Alias;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Employee extends Audit {

    private Long id;

    private String fullName;

    private Long positionId;

    private Position position;

    private String employeeId;

    private Long teamId;

    private Team team;

}
