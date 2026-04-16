package com.cx.workload.domain.request;

import com.cx.workload.utils.constants.MessageConstants;
import com.cx.workload.utils.constants.ValidationConstants;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class EmployeeUpdateRequest {

    @NotBlank(message = MessageConstants.EMPLOYEE.VALIDATION_FULLNAME_REQUIRED)
    @Size(max = ValidationConstants.EMPLOYEE.FULLNAME_MAX_LENGTH, message = MessageConstants.EMPLOYEE.VALIDATION_FULLNAME_SIZE)
    private String fullName;

    @NotNull(message = MessageConstants.EMPLOYEE.VALIDATION_POSITION_REQUIRED)
    private Long positionId;

    @NotNull(message = MessageConstants.EMPLOYEE.VALIDATION_ID_REQUIRED)
    private String employeeId;

    private Long teamId;

}
