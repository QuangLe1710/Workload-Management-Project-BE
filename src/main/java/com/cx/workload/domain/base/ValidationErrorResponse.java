package com.cx.workload.domain.base;

import lombok.*;
import lombok.experimental.Accessors;

@Getter
@Setter
@Accessors(chain = true)
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ValidationErrorResponse {

    private String field;

    private String message;

    private String errorTitle;
}
