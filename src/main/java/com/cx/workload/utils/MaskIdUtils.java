package com.cx.workload.utils;

public class MaskIdUtils {
    public static String maskEmployeeId(String employeeId) {
        if (employeeId == null || employeeId.isEmpty()) {
            return employeeId;
        }
        if (employeeId.length() <= 5) {
            return employeeId;
        }
        String prefix = employeeId.substring(0, 2);
        String suffix = employeeId.substring(employeeId.length() - 3);

        String maskedPart = "X".repeat(employeeId.length() - 5);
        return prefix + maskedPart + suffix;
    }
}
