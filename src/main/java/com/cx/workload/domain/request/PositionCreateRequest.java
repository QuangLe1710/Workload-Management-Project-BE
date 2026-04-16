package com.cx.workload.domain.request;

import com.cx.workload.utils.constants.MessageConstants;
import com.cx.workload.utils.constants.ValidationConstants;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class PositionCreateRequest {

    @NotBlank(message = MessageConstants.POSITION.VALIDATION_NAME_REQUIRED)
    @Size(max = ValidationConstants.POSITION.NAME_MAX_LENGTH, message = MessageConstants.POSITION.VALIDATION_NAME_SIZE)
    private String name;

}
