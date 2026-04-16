package com.cx.workload.domain.request;

import com.cx.workload.utils.constants.MessageConstants;
import com.cx.workload.utils.constants.ValidationConstants;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class MasterSettingCreateRequest {

    @NotBlank(message = MessageConstants.MASTER_SETTING.VALIDATION_GROUP_CODE_REQUIRED)
    @Size(max = ValidationConstants.MASTER_SETTING.GROUP_CODE_MAX_LENGTH, message = MessageConstants.MASTER_SETTING.VALIDATION_GROUP_CODE_SIZE)
    private String groupCode;

    @NotBlank(message = MessageConstants.MASTER_SETTING.VALIDATION_CODE_REQUIRED)
    @Size(max = ValidationConstants.MASTER_SETTING.CODE_MAX_LENGTH, message = MessageConstants.MASTER_SETTING.VALIDATION_CODE_SIZE)
    private String code;

    @NotBlank(message = MessageConstants.MASTER_SETTING.VALIDATION_VALUE_REQUIRED)
    private String value;

    @Size(max = ValidationConstants.MASTER_SETTING.DESCRIPTION_MAX_LENGTH, message = MessageConstants.MASTER_SETTING.VALIDATION_DESCRIPTION_SIZE)
    private String description;

}
