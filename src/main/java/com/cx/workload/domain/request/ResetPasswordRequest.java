package com.cx.workload.domain.request;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ResetPasswordRequest {

    @JsonIgnore
    private Long userId;

    @NotBlank
    private String oldPassword;

    @NotBlank
    private String newPassword;

}
