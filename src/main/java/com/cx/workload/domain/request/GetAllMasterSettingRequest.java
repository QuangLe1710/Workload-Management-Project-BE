package com.cx.workload.domain.request;

import com.cx.workload.domain.base.PageInfoRequest;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
@Builder
public class GetAllMasterSettingRequest extends PageInfoRequest {

    private String groupCode;

    private String code;

    private String value;

}
