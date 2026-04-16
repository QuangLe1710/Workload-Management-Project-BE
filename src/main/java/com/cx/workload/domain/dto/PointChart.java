package com.cx.workload.domain.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PointChart {
    private Long id;
    private String name;
    private int point;
}
