package com.cx.workload.utils;

import com.cx.workload.config.exception.InvalidException;
import com.cx.workload.utils.constants.CommonConstants;
import com.cx.workload.utils.constants.MessageConstants;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.DateUtil;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Arrays;
import java.util.List;

@Slf4j
public class DatetimeUtils {

    private DatetimeUtils() {
    }

    public static String convertDateFormat(LocalDate inputDate) {
        if (inputDate == null) {
            return null;
        }
        DateTimeFormatter formatter = DateTimeFormatter.ISO_LOCAL_DATE;
        return inputDate.format(formatter);
    }

    public static String convertTimeFormat(LocalTime inputTime) {
        if (inputTime == null) {
            return null;
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(CommonConstants.DateTime.TIME_FORMAT);
        return inputTime.format(formatter);
    }

    public static String convertToSpecificDateFormat(LocalDate date) {
        if (date == null) {
            return null;
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(CommonConstants.DateTime.DATE_FORMAT);
        return date.format(formatter);
    }

    /**
     * Format LocalDateTime to default datetime format (dd-MM-yyyy HH:mm:ss)
     *
     * @param dateTime The LocalDateTime to format
     * @return Formatted datetime string or null if input is null
     */
    public static String formatDateTime(LocalDateTime dateTime) {
        if (dateTime == null) {
            return null;
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(CommonConstants.DateTime.DATETIME_FORMAT);
        return dateTime.format(formatter);
    }

    /**
     * Format LocalDateTime with custom pattern
     *
     * @param dateTime The LocalDateTime to format
     * @param pattern  The custom pattern (e.g., "dd-MM-yyyy HH:mm:ss")
     * @return Formatted datetime string or null if input is null
     */
    public static String formatDateTime(LocalDateTime dateTime, String pattern) {
        if (dateTime == null) {
            return null;
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern);
        return dateTime.format(formatter);
    }

    /**
     * Parse an ISO-like datetime string with offset (examples: "2026-02-23T16:48:36.150+0900" or "2026-02-23T16:48:36.150+09:00")
     * and convert to LocalDateTime in the system default timezone.
     * Returns null if the input is null/blank or cannot be parsed.
     */
    public static LocalDateTime parseToLocalDateTime(String input) {
        if (input == null || input.isBlank()) return null;

        // Try common offset formats: ISO_OFFSET (expects +09:00) and pattern with +0900
        List<DateTimeFormatter> formatters = Arrays.asList(
                DateTimeFormatter.ISO_OFFSET_DATE_TIME,
                DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSSZ"),
                DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ssZ")
        );

        for (DateTimeFormatter formatter : formatters) {
            try {
                OffsetDateTime odt = OffsetDateTime.parse(input, formatter);
                return odt.atZoneSameInstant(ZoneId.systemDefault()).toLocalDateTime();
            } catch (DateTimeParseException ignored) {
                // try next
            }
        }

        // Fallback: try parse without offset (plain LocalDateTime)
        try {
            return LocalDateTime.parse(input, DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss.SSS"));
        } catch (DateTimeParseException ignored) {
            return null;
        }
    }

    /**
     * Parse an Excel Cell into a LocalDate object.
     * Supports numeric date cells and common string formats (e.g., "yyyy-MM-dd", "dd/MM/yyyy").
     *
     * @param cell The Excel cell to parse
     * @return Parsed LocalDate or null if the input is null, empty, or invalid
     */
    public static LocalDate parseLocalDate(Cell cell) {
        if (cell == null) return null;

        if (cell.getCellType() == CellType.NUMERIC && DateUtil.isCellDateFormatted(cell)) {
            return cell.getDateCellValue().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        }

        String dateStr = ImportExcelUtils.getCellValueAsString(cell).trim();
        if (dateStr.isEmpty() || dateStr.equals("-")) return null;

        try {
            if (dateStr.contains("-")) {
                return LocalDate.parse(dateStr, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
            } else if (dateStr.contains("/")) {
                if (dateStr.split("/")[0].length() == 4) {
                    return LocalDate.parse(dateStr, DateTimeFormatter.ofPattern("yyyy/MM/dd"));
                } else {
                    return LocalDate.parse(dateStr, DateTimeFormatter.ofPattern("dd/MM/yyyy"));
                }
            }
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException(dateStr);
        }
        throw new IllegalArgumentException(dateStr);
    }

    /**
     * Tính toán ngày Cutoff dựa trên ngày hiện tại.
     * Sử dụng cho code Production thông thường.
     *
     * @param cutoffDay Ngày cutoff cấu hình trong DB
     * @return LocalDateTime đã được tính toán
     */
    public static LocalDateTime calculateCutoffDate(int cutoffDay) {
        return calculateCutoffDate(cutoffDay, LocalDateTime.now());
    }

    /**
     * Hàm Overload hỗ trợ truyền custom thời gian.
     * Cực kỳ hữu ích khi viết Unit Test hoặc khi cần tính cutoff cho 1 ngày cụ thể trong quá khứ/tương lai.
     *
     * @param cutoffDay Ngày cutoff cấu hình trong DB
     * @param now       Thời điểm mốc để tính toán
     * @return LocalDateTime đã được tính toán
     */
    public static LocalDateTime calculateCutoffDate(int cutoffDay, LocalDateTime now) {
        LocalDateTime cutoffDate;

        if (now.getDayOfMonth() <= cutoffDay) {
            // Lùi về 1 tháng trước
            LocalDateTime lastMonth = now.minusMonths(1);
            // Lấy ngày nhỏ hơn giữa cutoffDay và số ngày tối đa của tháng trước
            int validDay = Math.min(cutoffDay, lastMonth.toLocalDate().lengthOfMonth());
            cutoffDate = lastMonth.withDayOfMonth(validDay).with(LocalTime.MIN);
        } else {
            // Tính cho tháng hiện tại
            int validDay = Math.min(cutoffDay, now.toLocalDate().lengthOfMonth());
            // Giữ đúng logic plusNanos(1) của bạn
            cutoffDate = now.withDayOfMonth(validDay).with(LocalTime.MIN).plusNanos(1);
        }

        return cutoffDate;
    }

    /**
     * Tính toán thời điểm kết thúc của kỳ làm việc hiện tại (End Time).
     *
     * @param cutoffDay Ngày cutoff cấu hình trong DB
     * @param now       Thời điểm mốc để tính toán
     * @return LocalDateTime là phần tư giây cuối cùng trước khi sang kỳ mới (VD: 23:59:59)
     */
    public static LocalDateTime calculateCutoffEndDate(int cutoffDay, LocalDateTime now) {
        // Lấy ngày bắt đầu của kỳ hiện tại
        LocalDateTime startTime = calculateCutoffDate(cutoffDay, now);

        // An toàn nhảy sang tháng tiếp theo (set ngày về mùng 1 để tránh lỗi độ dài tháng)
        LocalDateTime nextMonth = startTime.plusMonths(1).withDayOfMonth(1);

        // Tìm ngày Cutoff của tháng tiếp theo
        int validDay = Math.min(cutoffDay, nextMonth.toLocalDate().lengthOfMonth());
        LocalDateTime nextCycleStart = nextMonth.withDayOfMonth(validDay).with(LocalTime.MIN);

        // Trừ đi 1 nano giây để lấy thời điểm cuối cùng của kỳ hiện tại
        return nextCycleStart.minusNanos(1);
    }

    /**
     * Tính toán khoảng thời gian làm việc của một Tháng cụ thể.
     * VD: Truyền vào tháng 3/2026, cutoff = 25 -> Trả về [25/02/2026 00:00:00, 24/03/2026 23:59:59.999]
     *
     * @param targetMonth Tháng cần tính toán
     * @param cutoffDay Ngày chốt công
     * @return Mảng chứa [startTime, endTime]
     */
    public static LocalDateTime[] calculatePeriodByTargetMonth(LocalDateTime targetMonth, int cutoffDay) {
        // Đưa mốc thời gian về 00:00:00 ngày mùng 1 của tháng được yêu cầu để làm chuẩn
        LocalDateTime firstDayOfTargetMonth = targetMonth.withDayOfMonth(1).with(LocalTime.MIN);

        // 1. Tính Start Time (Thuộc về tháng trước đó)
        LocalDateTime previousMonth = firstDayOfTargetMonth.minusMonths(1);
        int startDay = Math.min(cutoffDay, previousMonth.toLocalDate().lengthOfMonth());
        LocalDateTime startTime = previousMonth.withDayOfMonth(startDay);

        // 2. Tính End Time (Thuộc về tháng hiện tại, trừ đi 1 nanosecond)
        int endDay = Math.min(cutoffDay, firstDayOfTargetMonth.toLocalDate().lengthOfMonth());
        LocalDateTime endTime = firstDayOfTargetMonth.withDayOfMonth(endDay).minusNanos(1);

        return new LocalDateTime[]{startTime, endTime};
    }
}