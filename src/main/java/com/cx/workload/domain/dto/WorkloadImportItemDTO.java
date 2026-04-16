package com.cx.workload.domain.dto;

import lombok.Getter;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Getter
@Setter
public class WorkloadImportItemDTO {

    private Integer rowNum;

    private String projectCode;

    private String projectName;

    private String requestNumber;

    private String requestTitle;

    private String shortDescription;

    private String gdcPic;

    private String Complexity;

    private String reqType;

    private String invalidDateValue;

    private boolean hasDateFormatError = false;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate dueDate;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate startDate;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate endDate;

}
