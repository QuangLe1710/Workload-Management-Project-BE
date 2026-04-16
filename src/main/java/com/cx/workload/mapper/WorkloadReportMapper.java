package com.cx.workload.mapper;

import com.cx.workload.domain.dto.WorkloadReportItemDTO;
import com.cx.workload.domain.request.WorkloadReportRequest;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface WorkloadReportMapper {

    List<WorkloadReportItemDTO> getWorkloadReport(WorkloadReportRequest request);

}
