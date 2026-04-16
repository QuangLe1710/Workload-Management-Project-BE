package com.cx.workload.domain.request;

import lombok.Getter;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
public class WorkloadReportRequest {

    private Long teamId;

    private List<Long> projectIds;

    private String employeeId;

    private String employeeName;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate startDate;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate endDate;

    private Integer page = 0;

    private Integer size = 10;

}
