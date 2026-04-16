package com.cx.workload.domain.request;

import com.cx.workload.utils.constants.MessageConstants;
import com.cx.workload.utils.constants.ValidationConstants;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class TeamUpdateRequest {

    @NotBlank(message = MessageConstants.TEAM.VALIDATION_NAME_REQUIRED)
    @Size(max = ValidationConstants.TEAM.NAME_MAX_LENGTH, message = MessageConstants.TEAM.VALIDATION_NAME_SIZE)
    private String name;

    @NotBlank(message = MessageConstants.TEAM.VALIDATION_CODE_REQUIRED)
    @Size(max = ValidationConstants.TEAM.CODE_MAX_LENGTH, message = MessageConstants.TEAM.VALIDATION_CODE_SIZE)
    private String code;

    @Size(max = ValidationConstants.TEAM.DESCRIPTION_MAX_LENGTH, message = MessageConstants.TEAM.VALIDATION_DESCRIPTION_SIZE)
    private String description;

    private Long leaderId;

}
