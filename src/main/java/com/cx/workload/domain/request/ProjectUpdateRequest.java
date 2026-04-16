package com.cx.workload.domain.request;

import lombok.Data;

@Data
public class ProjectUpdateRequest {
    private String code;

    private String name;

    private String token;

    private String key;

    private Long teamId;
}
