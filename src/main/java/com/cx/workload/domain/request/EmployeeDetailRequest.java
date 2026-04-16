package com.cx.workload.domain.request;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
public class EmployeeDetailRequest {

    private LocalDateTime startDate;

    private LocalDateTime endDate;

}
