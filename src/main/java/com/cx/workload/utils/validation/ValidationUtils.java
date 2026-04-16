package com.cx.workload.utils.validation;

public final class ValidationUtils {
    public static boolean stringIsNullOrEmpty(String value) {
        return value == null || value.trim().isEmpty();
    }
}
