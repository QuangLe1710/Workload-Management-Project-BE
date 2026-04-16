package com.cx.workload.utils.jira;

import java.util.List;
import java.util.Map;

public final class JiraLabelValidator {

    private static final Map<String, Long> LABEL_TO_CODE = Map.of(
            "C1", 1L,
            "C2", 2L,
            "C3", 3L,
            "C4", 4L,
            "C5", 5L
    );

    /**
     * Returns the numeric code (1..5) when labels contains exactly one element and that
     * element equals C1..C5 (case-insensitive). Returns null otherwise.
     */
    public static Long getValidLabel(List<String> labels) {
        if (labels == null || labels.isEmpty()) return null;

        Long result = null;
        int validCount = 0;

        for (String label : labels) {
            if (label == null) continue;

            String key = label.trim().toUpperCase();
            Long code = LABEL_TO_CODE.get(key);

            if (code != null) {
                validCount++;
                result = code;

                if (validCount > 1) {
                    return null;
                }
            }
        }

        return validCount == 1 ? result : null;
    }
}

