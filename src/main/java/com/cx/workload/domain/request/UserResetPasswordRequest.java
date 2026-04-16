package com.cx.workload.domain.request;

import com.cx.workload.utils.constants.MessageConstants;
import com.cx.workload.utils.constants.ValidationConstants;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserResetPasswordRequest {

    @NotBlank(message = MessageConstants.USER.VALIDATION_PASSWORD_REQUIRED)
    @Size(
        min = ValidationConstants.USER.PASSWORD_MIN_LENGTH,
        max = ValidationConstants.USER.PASSWORD_MAX_LENGTH,
        message = MessageConstants.USER.VALIDATION_PASSWORD_SIZE
    )
    private String newPassword;

}
