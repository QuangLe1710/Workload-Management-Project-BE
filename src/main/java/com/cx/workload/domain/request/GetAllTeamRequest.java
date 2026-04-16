package com.cx.workload.domain.request;

import com.cx.workload.domain.base.PageInfoRequest;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class GetAllTeamRequest extends PageInfoRequest {

    private String name;

    private String code;

}
