package com.cx.workload.config.exception;

import com.cx.workload.controller.base.APIResponse;
import com.cx.workload.controller.base.ResponseHeader;
import com.cx.workload.controller.base.ResponseUtils;
import com.cx.workload.domain.base.ValidationErrorResponse;
import com.cx.workload.utils.constants.MessageConstants;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.HandlerMethodValidationException;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.multipart.MaxUploadSizeExceededException;
import org.springframework.web.servlet.NoHandlerFoundException;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestControllerAdvice
@RequiredArgsConstructor
public class ExceptionHandlerConfig {

    private static final Logger log = LoggerFactory.getLogger(ExceptionHandlerConfig.class);

    private final MessageSource messageSource;
    private final ResponseHeader responseHeader;

    @Value("${spring.servlet.multipart.max-file-size}")
    private String maxFileSizeStr;

    @ExceptionHandler(WorkloadException.class)
    protected ResponseEntity<APIResponse<?>> handleWorkloadException(WorkloadException ex) {
        log.error("[WorkloadException] Code: {}, MessageCode: {}, Status: {}",
                ex.getCode(), ex.getMessage(), ex.getStatus(), ex);
        String message = ex.getNoUseMessageUtils()
                ? ex.getMessage()
                : resolveMessage(ex.getMessageCode(), null);

        return buildErrorResponse(ex.getStatus(), ex.getCode(), ex.getMessageCode(), message, ex.getErrorData());
    }

    @ExceptionHandler(InvalidException.class)
    protected ResponseEntity<APIResponse<?>> handleInvalidException(InvalidException ex) {
        log.error("[InvalidException] Code: {}, MessageCode: {}, Status: {}, Params: {}",
                ex.getCode(), ex.getMessageCode(), ex.getStatus(), ex.getParams(), ex);
        String message = resolveMessage(ex.getMessageCode(), ex.getParams());
        return buildErrorResponse(ex.getStatus(), ex.getCode(), ex.getMessageCode(), message, ex.getErrorData());
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    protected ResponseEntity<APIResponse<?>> handleResourceNotFoundException(ResourceNotFoundException ex) {
        log.error("[ResourceNotFoundException] Code: {}, MessageCode: {}, Status: {}, Params: {}",
                ex.getCode(), ex.getMessageCode(), ex.getStatus(), ex.getParams(), ex);
        String message = resolveMessage(ex.getMessageCode(), ex.getParams());
        return buildErrorResponse(ex.getStatus(), ex.getCode(), ex.getMessageCode(), message, ex.getErrorData());
    }

    @ExceptionHandler(BadCredentialsException.class)
    protected ResponseEntity<APIResponse<?>> handleBadCredentialsException(BadCredentialsException ex) {
        log.error("[BadCredentialsException] {}", ex.getMessage(), ex);
        String message = messageSource.getMessage(ex.getMessage(), null, LocaleContextHolder.getLocale());
        return ResponseUtils.error(responseHeader.getHeader(), HttpStatus.UNAUTHORIZED, 401,
                message, ex.getMessage());
    }

    @ExceptionHandler(AccessDeniedException.class)
    protected ResponseEntity<APIResponse<?>> handleAccessDeniedException(AccessDeniedException ex) {
        log.error("[AccessDeniedException] Access denied: {}", ex.getMessage(), ex);
        String message = messageSource.getMessage(
                MessageConstants.AUTHENTICATION.FORBIDDEN.messageCode(),
                null,
                LocaleContextHolder.getLocale()
        );
        return ResponseUtils.error(
                responseHeader.getHeader(),
                HttpStatus.FORBIDDEN,
                MessageConstants.AUTHENTICATION.FORBIDDEN.code(),
                message,
                MessageConstants.AUTHENTICATION.FORBIDDEN.messageCode()
        );
    }

    @ExceptionHandler(Exception.class)
    protected ResponseEntity<APIResponse<?>> handleGenericException(Exception ex) {
        log.error("[Unhandled Exception] {}", ex.getMessage(), ex);
        return ResponseUtils.error(responseHeader.getHeader(), HttpStatus.INTERNAL_SERVER_ERROR, 500,
                "Internal server error. Please contact support.", "error.internal");
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    protected ResponseEntity<APIResponse<?>> handleValidationException(MethodArgumentNotValidException ex) {
        log.error("[ValidationException] Validation failed: {}", ex.getMessage());

        List<ValidationErrorResponse> errors =
                ex.getBindingResult().getFieldErrors().stream()
                        .map(error -> {
                            String messageKey = "error.validation";

                            return ValidationErrorResponse.builder()
                                    .field(error.getField())
                                    .message(error.getDefaultMessage())
                                    .errorTitle(messageKey)
                                    .build();
                        })
                        .collect(Collectors.toList());

        return ResponseUtils.error(responseHeader.getHeader(), HttpStatus.BAD_REQUEST, 400,
                errors, "error.validation");
    }

    @ExceptionHandler(HandlerMethodValidationException.class)
    protected ResponseEntity<APIResponse<?>> handleHandlerMethodValidationException(HandlerMethodValidationException ex) {
        log.error("[HandlerMethodValidationException] Method validation failed: {}", ex.getMessage());

        List<ValidationErrorResponse> errors = ex.getAllErrors().stream()
                .map(error -> {
                    String field = error.getCodes() != null && error.getCodes().length > 0
                            ? error.getCodes()[0]
                            : "unknown";

                    return ValidationErrorResponse.builder()
                            .field(field)
                            .message(error.getDefaultMessage())
                            .errorTitle("error.validation")
                            .build();
                })
                .collect(Collectors.toList());

        return ResponseUtils.error(responseHeader.getHeader(), HttpStatus.BAD_REQUEST, 400,
                errors, "error.validation");
    }

    @ExceptionHandler(MissingServletRequestParameterException.class)
    protected ResponseEntity<APIResponse<?>> handleMissingParams(MissingServletRequestParameterException ex) {
        log.error("[MissingParameterException] Missing parameter: {}", ex.getParameterName());

        String message = String.format("Required parameter '%s' is missing", ex.getParameterName());
        return ResponseUtils.error(responseHeader.getHeader(), HttpStatus.BAD_REQUEST, 400,
                message, "error.missing.parameter");
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    protected ResponseEntity<APIResponse<?>> handleTypeMismatch(MethodArgumentTypeMismatchException ex) {
        log.error("[TypeMismatchException] Invalid type for parameter: {}", ex.getName());

        String message = String.format("Invalid value for parameter '%s'", ex.getName());
        return ResponseUtils.error(responseHeader.getHeader(), HttpStatus.BAD_REQUEST, 400,
                message, "error.type.mismatch");
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    protected ResponseEntity<APIResponse<?>> handleMessageNotReadable(
            HttpMessageNotReadableException ex) {
        log.error("[MessageNotReadableException] Malformed JSON request: {}", ex.getMessage());

        return ResponseUtils.error(responseHeader.getHeader(), HttpStatus.BAD_REQUEST, 400,
                "Malformed JSON request", "error.malformed.json");
    }

    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    protected ResponseEntity<APIResponse<?>> handleMethodNotSupported(HttpRequestMethodNotSupportedException ex) {
        log.error("[MethodNotSupportedException] Method not supported: {}", ex.getMethod());

        String message = String.format("HTTP method '%s' is not supported for this endpoint", ex.getMethod());
        return ResponseUtils.error(responseHeader.getHeader(), HttpStatus.METHOD_NOT_ALLOWED, 405,
                message, "error.method.not.supported");
    }

    @ExceptionHandler(NoHandlerFoundException.class)
    protected ResponseEntity<APIResponse<?>> handleNotFound(NoHandlerFoundException ex) {
        log.error("[NotFoundException] Endpoint not found: {}", ex.getRequestURL());

        return ResponseUtils.error(responseHeader.getHeader(), HttpStatus.NOT_FOUND, 404,
                "Endpoint not found", "error.not.found");
    }

    @ExceptionHandler(SecurityException.class)
    protected ResponseEntity<APIResponse<?>> handleSecurityException(SecurityException ex) {
        log.error("[SecurityException] Status: {}, Code: {}, MessageCode: {}",
                ex.getStatus(), ex.getCode(), ex.getMessageCode(), ex);
        String message = resolveMessage(ex.getMessageCode(), null);
        return ResponseUtils.error(
                responseHeader.getHeader(),
                ex.getStatus(),
                ex.getCode(),
                message,
                ex.getMessageCode()
        );
    }

    private ResponseEntity<APIResponse<?>> buildErrorResponse(
            HttpStatus status,
            int code,
            String messageCode,
            String translatedMessage,
            Object errorData) {

        if (errorData != null) {
            APIResponse<Object> response = new APIResponse<>();
            response.setCode(code);
            response.setErrorTitle(messageCode);
            response.setMessage(translatedMessage);
            response.setData(errorData);
            return new ResponseEntity<>(response, responseHeader.getHeader(), status);
        } else {
            return ResponseUtils.error(
                    responseHeader.getHeader(),
                    status,
                    code,
                    translatedMessage,
                    messageCode
            );
        }
    }

    private String resolveMessage(String messageCode, Object[] params) {
        if (messageCode == null || messageCode.trim().isEmpty()) {
            return "";
        }
        try {
            return messageSource.getMessage(messageCode, params, LocaleContextHolder.getLocale());
        } catch (org.springframework.context.NoSuchMessageException e) {
            log.warn("Message key not found: '{}'. Using raw string as fallback.", messageCode);
            return messageCode;
        }
    }

}
