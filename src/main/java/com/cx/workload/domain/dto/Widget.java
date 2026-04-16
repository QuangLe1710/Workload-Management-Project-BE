package com.cx.workload.domain.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class Widget {

    private int id;

    private String label;

    private Long number;

}
