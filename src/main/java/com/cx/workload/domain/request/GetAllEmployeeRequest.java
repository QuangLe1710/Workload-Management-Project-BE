package com.cx.workload.domain.request;

import com.cx.workload.domain.base.PageInfoRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@Data
public class GetAllEmployeeRequest extends PageInfoRequest {

    private String fullName;

    private String positionName;

    private String employeeId;

    private Boolean isPaging = true;

    @JsonIgnore
    private Long teamId;

    @JsonIgnore
    private Long projectId;
}
