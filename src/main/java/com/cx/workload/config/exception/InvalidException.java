package com.cx.workload.config.exception;

import com.cx.workload.utils.constants.MessageConstants;
import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;

@Getter
@Setter
public class InvalidException extends RuntimeException {

    private HttpStatus status = HttpStatus.BAD_REQUEST;
    private int code;
    private String messageCode;
    private String[] params;
    private Object errorData;

    public InvalidException(int code, String message) {
        super(message);
        this.code = code;
        this.messageCode = message;
    }

    public InvalidException(int code, String message, String[] params) {
        super(message);
        this.code = code;
        this.messageCode = message;
        this.params = params;
    }

    public InvalidException(MessageConstants.ErrorMessage errorMessage) {
        this(errorMessage.code(), errorMessage.messageCode());
    }

    public InvalidException(MessageConstants.ErrorMessage errorMessage, String[] params) {
        this(errorMessage.code(), errorMessage.messageCode(), params);
    }

}