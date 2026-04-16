package com.cx.workload.domain.request;

import com.cx.workload.domain.base.PageInfoRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class GetAllProjectRequest extends PageInfoRequest {

    private String code;

    private String name;

    @JsonIgnore
    private Long teamIdByToken;

    @JsonIgnore
    private Long projectId;

    private Boolean isPaging = true;
}
