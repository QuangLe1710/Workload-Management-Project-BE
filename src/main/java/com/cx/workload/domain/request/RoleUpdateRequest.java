package com.cx.workload.domain.request;

import com.cx.workload.utils.constants.MessageConstants;
import com.cx.workload.utils.constants.ValidationConstants;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RoleUpdateRequest {

    @NotBlank(message = MessageConstants.ROLE.VALIDATION_CODE_REQUIRED)
    @Size(max = ValidationConstants.ROLE.CODE_MAX_LENGTH, message = MessageConstants.ROLE.VALIDATION_CODE_SIZE)
    private String code;

    @NotBlank(message = MessageConstants.ROLE.VALIDATION_NAME_REQUIRED)
    @Size(max = ValidationConstants.ROLE.NAME_MAX_LENGTH, message = MessageConstants.ROLE.VALIDATION_NAME_SIZE)
    private String name;

}
