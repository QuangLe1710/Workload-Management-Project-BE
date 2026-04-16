package com.cx.workload.domain.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class TaskChart {

    private Long id;

    private String name;

    private int c1 = 0;

    private int c2 = 0;

    private int c3 = 0;

    private int c4 = 0;

    private int c5 = 0;

}
