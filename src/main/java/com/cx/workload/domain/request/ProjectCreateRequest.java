package com.cx.workload.domain.request;

import lombok.Data;

@Data
public class ProjectCreateRequest {
    private String code;

    private String name;

    private String token;

    private String key;

    private Long teamId;
}
