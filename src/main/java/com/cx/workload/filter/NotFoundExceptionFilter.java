package com.cx.workload.filter;

import com.cx.workload.controller.base.APIResponse;
import com.cx.workload.controller.base.ResponseHeader;
import com.cx.workload.controller.base.ResponseUtils;
import com.cx.workload.utils.constants.MessageConstants;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.servlet.HandlerExecutionChain;
import org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerMapping;

import java.io.IOException;

/**
 * Filter to catch requests to non-existent endpoints and return a consistent error response.
 * This filter checks if a handler exists for the incoming request.
 * If no handler is found, it returns a 404 error in the same format as other API errors.
 */
@Component
@RequiredArgsConstructor
public class NotFoundExceptionFilter extends OncePerRequestFilter {

    private final RequestMappingHandlerMapping handlerMapping;
    private final ObjectMapper objectMapper;
    private final MessageSource messageSource;
    private final ResponseHeader responseHeader;

    @Value("${server.servlet.context-path:/}")
    private String contextPath;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        try {
            // Check if a handler exists for this request
            HandlerExecutionChain handler = handlerMapping.getHandler(request);
            
            if (handler == null) {
                // No handler found - return 404 error
                handleNotFound(request, response);
                return;
            }
            
            // Handler exists, continue with the filter chain
            filterChain.doFilter(request, response);
            
        } catch (Exception e) {
            // If any exception occurs during handler lookup, continue with filter chain
            // and let the exception be handled by the global exception handler
            filterChain.doFilter(request, response);
        }
    }

    private void handleNotFound(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String message = messageSource.getMessage(
                MessageConstants.API.NOT_FOUND.messageCode(), 
                null, 
                LocaleContextHolder.getLocale()
        );
        
        APIResponse<?> apiResponse = ResponseUtils.error(
                responseHeader.getHeader(),
                HttpStatus.NOT_FOUND,
                MessageConstants.API.NOT_FOUND.code(),
                message,
                MessageConstants.API.NOT_FOUND.messageCode()
        ).getBody();

        response.setStatus(HttpServletResponse.SC_NOT_FOUND);
        response.setContentType("application/json");
        response.getWriter().write(objectMapper.writeValueAsString(apiResponse));
    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        String path = request.getRequestURI();
        
        // Remove context path if present
        if (contextPath != null && !contextPath.equals("/") && path.startsWith(contextPath)) {
            path = path.substring(contextPath.length());
        }
        
        // Don't filter static resources or swagger endpoints
        return path.startsWith("/swagger-ui") || 
               path.startsWith("/v3/api-docs") || 
               path.startsWith("/swagger-resources") ||
               path.startsWith("/webjars");
    }
}
