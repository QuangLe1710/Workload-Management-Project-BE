package com.cx.workload.utils;

import com.cx.workload.config.exception.InvalidException;
import com.cx.workload.config.exception.WorkloadException;
import com.cx.workload.controller.base.MessageUtils;
import com.cx.workload.utils.constants.MessageConstants;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.DateUtil;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

@Slf4j
public class ImportExcelUtils {

    // --- TRANSFORM CELL TO STRING (For Text) ---
    public static String getCellValueAsString(Cell cell) {
        if (cell == null) return "";
        return switch (cell.getCellType()) {
            case STRING -> cell.getStringCellValue().trim();
            case NUMERIC -> {
                if (DateUtil.isCellDateFormatted(cell)) yield cell.getDateCellValue().toString();
                yield String.valueOf((long) cell.getNumericCellValue());
            }
            case BOOLEAN -> String.valueOf(cell.getBooleanCellValue());
            case FORMULA -> {
                try { yield cell.getStringCellValue().trim(); }
                catch (Exception e) { yield String.valueOf((long) cell.getNumericCellValue()); }
            }
            default -> "";
        };
    }

    // --- HELPER CONVERT COMPLEXITY TO POINT ---
    public static Long convertComplexityToPoint(String complexity) {
        if (complexity == null || complexity.trim().isEmpty()) return 0L;

        return switch (complexity.trim().toUpperCase()) {
            case "C1", "1" -> 1L;
            case "C2", "2" -> 2L;
            case "C3", "3" -> 3L;
            case "C4", "4" -> 4L;
            case "C5", "5" -> 5L;
            default -> 0L;
        };
    }

    // Helper excel extract name employee
    public static String extractNameFromPicRaw(String picRaw, String empIdStr) {
        String name = picRaw.replace(empIdStr, "")
                .replaceAll("[\\(\\)\\[\\]\\-]", "") // Remove brackets and dashes
                .trim();

        return name.isEmpty() ? "Unknown Name (" + empIdStr + ")" : name;
    }

    /**
     * Helper: Tách và Validate chuỗi format "CODE_Name"
     * Bắt buộc phải có dấu "_" và cả 2 phần không được rỗng.
     */
    public static String[] extractProjectInfo(String rawName) {
        if (rawName == null || !rawName.contains("_")) {
            throwFormatError(rawName);
        }

        // Tách chuỗi tại dấu "_" ĐẦU TIÊN
        String[] parts = rawName.split("_", 2);
        String code = parts[0].trim();
        String name = parts[1].trim();

        if (code.isEmpty() || name.isEmpty()) {
            throwFormatError(rawName);
        }

        return new String[]{code, name};
    }

    private static void throwFormatError(String rawName) {
        throw new InvalidException(
                MessageConstants.WORKLOADIMPORT.PROJECT_NAME_FORMAT_INVALID.code(),
                MessageUtils.getMessage(MessageConstants.WORKLOADIMPORT.PROJECT_NAME_FORMAT_INVALID.messageCode(), new Object[]{rawName})
        );
    }

}
