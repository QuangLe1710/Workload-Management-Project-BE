package com.cx.workload.domain.request;

import com.cx.workload.domain.base.PageInfoRequest;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class GetAllUsersRequest extends PageInfoRequest {

    private String username;

    private String fullName;

    private Long teamId;

    /**
     * Sort by role: asc / desc
     */
    private String sortByRole;

}
