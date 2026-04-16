package com.cx.workload.domain.request;

import com.cx.workload.utils.constants.MessageConstants;
import com.cx.workload.utils.constants.ValidationConstants;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserCreateRequest {

    @NotBlank(message = MessageConstants.USER.VALIDATION_USERNAME_REQUIRED)
    @Size(
        min = ValidationConstants.USER.USERNAME_MIN_LENGTH,
        max = ValidationConstants.USER.USERNAME_MAX_LENGTH,
        message = MessageConstants.USER.VALIDATION_USERNAME_SIZE
    )
    private String username;

    @NotBlank(message = MessageConstants.USER.VALIDATION_PASSWORD_REQUIRED)
    @Size(
        min = ValidationConstants.USER.PASSWORD_MIN_LENGTH,
        max = ValidationConstants.USER.PASSWORD_MAX_LENGTH,
        message = MessageConstants.USER.VALIDATION_PASSWORD_SIZE
    )
    private String password;

    @NotBlank(message = MessageConstants.USER.VALIDATION_FULLNAME_REQUIRED)
    @Size(
        max = ValidationConstants.USER.FULLNAME_MAX_LENGTH,
        message = MessageConstants.USER.VALIDATION_FULLNAME_SIZE
    )
    private String fullName;

    @NotNull(message = MessageConstants.USER.VALIDATION_ROLE_ID_REQUIRED)
    private Long roleId;

    private Long teamId;

    /**
     * Nếu user này là Team Leader, truyền teamId của team muốn gán làm leader.
     * Chỉ hợp lệ khi roleId tương ứng với role TEAM_LEADER.
     */
    private Long leadingTeamId;

}
