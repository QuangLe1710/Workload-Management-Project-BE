package com.cx.workload.controller.base;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.http.HttpStatus;

@Getter
@Setter
@NoArgsConstructor
public class APIResponse<T> {

    private int code;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private String message;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private String errorTitle;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private T data;

    public APIResponse(T data) {
        this.code = HttpStatus.OK.value();
        this.data = data;
    }

    public APIResponse(String message, T data) {
        this.code = HttpStatus.OK.value();
        this.message = message;
        this.data = data;
    }

    public APIResponse(String message) {
        this.code = HttpStatus.OK.value();
        this.message = message;
    }

    public APIResponse(int code, String message, T data) {
        this.code = code;
        this.message = message;
        this.data = data;
    }

    public APIResponse(int code, String message) {
        this.code = code;
        this.message = message;
    }

    public APIResponse(int code, String errorTitle, String message) {
        this.code = code;
        this.message = message;
        this.errorTitle = errorTitle;
    }

    public static APIResponse<?> error(int code, String errorTitle, String message) {
        return new APIResponse<>(code, errorTitle, message);
    }

    public static <T> APIResponse<T> error(int code, String errorTitle, T data) {
        APIResponse<T> response = new APIResponse<>();
        response.setCode(code);
        response.setErrorTitle(errorTitle);
        response.setData(data);
        return response;
    }

}
