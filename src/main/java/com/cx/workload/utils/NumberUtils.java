package com.cx.workload.utils;

/**
 * Small numeric parsing utilities.
 */
public final class NumberUtils {

    public static Long parseLongSafe(String value) {
        if (value == null || value.trim().isEmpty()) {
            return null;
        }
        try {
            return Long.parseLong(value.trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }
}

