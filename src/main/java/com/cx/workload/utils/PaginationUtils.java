package com.cx.workload.utils;

public class PaginationUtils {
    public static int calculateTotalPages(int totalElements, int pageSize) {
        if (totalElements <= 0 || pageSize <= 0) {
            return 0;
        }
        return (int) Math.ceil((double) totalElements / pageSize);
    }
}
