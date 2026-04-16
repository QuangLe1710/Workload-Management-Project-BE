package com.cx.workload.config.exception;

import com.cx.workload.utils.constants.MessageConstants;
import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public class SecurityException extends RuntimeException {

    private final HttpStatus status;
    private final int code;
    private final String messageCode;

    public SecurityException(MessageConstants.ErrorMessage errorMessage) {
        super(errorMessage.messageCode());
        this.code = errorMessage.code();
        this.messageCode = errorMessage.messageCode();
        this.status = HttpStatus.resolve(errorMessage.code()) != null
                ? HttpStatus.resolve(errorMessage.code())
                : HttpStatus.FORBIDDEN;
    }

}