package com.cx.workload.config.exception;

import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;

@Getter
@Setter
public class WorkloadException extends RuntimeException {

    private HttpStatus status = HttpStatus.INTERNAL_SERVER_ERROR;
    private int code;
    private String messageCode;
    private Boolean noUseMessageUtils = false;
    private Object errorData;

    public WorkloadException(int code, String message) {
        super(message);
        this.code = code;
        this.messageCode = message;
    }

    public WorkloadException(int code, String message, boolean noUseMessageUtils) {
        super(message);
        this.code = code;
        this.messageCode = message;
        this.noUseMessageUtils = noUseMessageUtils;
    }
}