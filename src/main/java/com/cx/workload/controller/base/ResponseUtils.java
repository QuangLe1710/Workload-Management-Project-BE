package com.cx.workload.controller.base;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

public class ResponseUtils {

    public static ResponseEntity<APIResponse<?>> ok(HttpHeaders headers, HttpStatus status, Object data) {
        APIResponse<?> response = new APIResponse<>(data);
        return new ResponseEntity<>(response, headers, status);
    }

    public static ResponseEntity<APIResponse<?>> ok(HttpHeaders headers, String message, Object data) {
        APIResponse<?> response = new APIResponse<>(message, data);
        return new ResponseEntity<>(response, headers, HttpStatus.OK);
    }

    public static ResponseEntity<APIResponse<?>> ok(HttpHeaders headers, String message) {
        APIResponse<?> response = new APIResponse<>(message);
        return new ResponseEntity<>(response, headers, HttpStatus.OK);
    }

    public static ResponseEntity<APIResponse<?>> ok(HttpHeaders headers, Object data) {
        return ok(headers, HttpStatus.OK, data);
    }

    public static ResponseEntity<APIResponse<?>> ok(HttpHeaders headers) {
        return ok(headers, HttpStatus.OK, null);
    }

    public static ResponseEntity<APIResponse<?>> error(HttpHeaders headers, HttpStatus status,
                                                       int code, String message, String titleError) {
        APIResponse<?> response = APIResponse.error(code, titleError, message);
        return new ResponseEntity<>(response, headers, status);
    }

    public static <T> ResponseEntity<PageResponse<T>> ok(HttpHeaders headers, PageResponse<T> body
    ) {
        return new ResponseEntity<>(body, headers, HttpStatus.OK);
    }

    public static ResponseEntity<APIResponse<?>> error(HttpHeaders headers, HttpStatus status,
                                                       int code, Object data, String titleError) {
        APIResponse<?> response = APIResponse.error(code, titleError, data);
        return new ResponseEntity<>(response, headers, status);
    }

}
