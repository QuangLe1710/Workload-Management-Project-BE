package com.cx.workload.domain.request;

import com.cx.workload.domain.base.PageInfoRequest;
import com.cx.workload.utils.constants.CommonConstants;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GetAllTaskRequest extends PageInfoRequest {

    private List<Long> projectIds;

    private List<Long> employeeIds;

    private LocalDateTime startTime;

    private LocalDateTime endTime;

    private String code;

    private Long projectId;

}
