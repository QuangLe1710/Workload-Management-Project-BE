package com.cx.workload.domain.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class Activity {

    private String id;

    private String type;

    private LocalDateTime timeCrawl;

}
