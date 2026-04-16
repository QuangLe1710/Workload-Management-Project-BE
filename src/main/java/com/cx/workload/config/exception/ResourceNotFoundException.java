package com.cx.workload.config.exception;

import com.cx.workload.utils.constants.MessageConstants;
import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;

@Getter
@Setter
public class ResourceNotFoundException extends RuntimeException {

    private HttpStatus status = HttpStatus.NOT_FOUND;
    private int code;
    private String messageCode;
    private String[] params;
    private Object errorData;

    public ResourceNotFoundException(int code, String message) {
        super(message);
        this.code = code;
        this.messageCode = message;
    }

    public ResourceNotFoundException(int code, String message, String[] params) {
        super(message);
        this.code = code;
        this.messageCode = message;
        this.params = params;
    }

    public ResourceNotFoundException(MessageConstants.ErrorMessage errorMessage) {
        this(errorMessage.code(), errorMessage.messageCode());
    }

    public ResourceNotFoundException(MessageConstants.ErrorMessage errorMessage, String[] params) {
        this(errorMessage.code(), errorMessage.messageCode(), params);
    }
}
