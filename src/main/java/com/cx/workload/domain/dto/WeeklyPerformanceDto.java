package com.cx.workload.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WeeklyPerformanceDto {

    private String week;   // Tên tuần (VD: 2026-W12)
    private Long tasks;    // Tổng số task hoàn thành
    private Long points;   // Tổng số point đạt được

}