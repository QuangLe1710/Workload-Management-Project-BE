package com.cx.workload.domain.request;

import com.cx.workload.utils.constants.MessageConstants;
import com.cx.workload.utils.constants.ValidationConstants;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserUpdateRequest {

    @NotBlank(message = MessageConstants.USER.VALIDATION_FULLNAME_REQUIRED)
    @Size(
        max = ValidationConstants.USER.FULLNAME_MAX_LENGTH,
        message = MessageConstants.USER.VALIDATION_FULLNAME_SIZE
    )
    private String fullName;

    @NotNull(message = MessageConstants.USER.VALIDATION_ROLE_ID_REQUIRED)
    private Long roleId;

    private Long teamId;

    private Boolean isActive;

    /**
     * Nếu user này là Team Leader, truyền teamId của team muốn gán làm leader.
     * Truyền null để hủy gán leader của user này khỏi team hiện tại.
     * Chỉ hợp lệ khi roleId tương ứng với role TEAM_LEADER.
     */
    private Long leadingTeamId;

}
