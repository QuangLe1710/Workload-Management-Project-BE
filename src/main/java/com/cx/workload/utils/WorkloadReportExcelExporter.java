package com.cx.workload.utils;

import com.cx.workload.domain.response.WorkloadReportResponse;
import com.cx.workload.domain.response.WorkloadReportResponse.EmployeeWorkloadDetail;
import com.cx.workload.domain.response.WorkloadReportResponse.PositionWorkloadDetail;
import com.cx.workload.domain.response.WorkloadReportResponse.ProjectWorkloadDetail;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.*;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;

public class WorkloadReportExcelExporter {

    // Column indices
    private static final int COL_TEAM       = 0;
    private static final int COL_PROJECT     = 1;
    private static final int COL_PROJECT_CODE = 2;
    private static final int COL_EMP_NAME    = 3;
    private static final int COL_EMP_ID      = 4;
    private static final int COL_EMP_STATUS  = 5;
    private static final int COL_ROLE        = 6;
    private static final int COL_SCOPE       = 7;
    private static final int COL_C1          = 8;
    private static final int COL_C2          = 9;
    private static final int COL_C3          = 10;
    private static final int COL_C4          = 11;
    private static final int COL_C5          = 12;
    private static final int TOTAL_COLS      = 13;

    private WorkloadReportExcelExporter() {}

    public static byte[] export(List<WorkloadReportResponse> reportData) throws IOException {
        try (XSSFWorkbook workbook = new XSSFWorkbook();
             ByteArrayOutputStream out = new ByteArrayOutputStream()) {

            XSSFSheet sheet = workbook.createSheet("Workload Report");

            // ── styles ──────────────────────────────────────────────────────────────
            CellStyle titleStyle   = createTitleStyle(workbook);
            CellStyle noteStyle    = createNoteStyle(workbook);
            CellStyle headerStyle  = createHeaderStyle(workbook);
            CellStyle dataStyle    = createDataStyle(workbook);
            CellStyle numberStyle  = createNumberStyle(workbook);
            CellStyle mergedStyle  = createMergedDataStyle(workbook);

            int rowIdx = 0;

            // ── Row 0 : Title ────────────────────────────────────────────────────
            Row titleRow = sheet.createRow(rowIdx++);
            titleRow.setHeightInPoints(22);
            Cell titleCell = titleRow.createCell(COL_TEAM);
            titleCell.setCellValue("Monthly Project - Member Effort Statistics by Team");
            titleCell.setCellStyle(titleStyle);
            sheet.addMergedRegion(new CellRangeAddress(0, 0, COL_TEAM, TOTAL_COLS - 1));

            // ── Row 1 : blank spacer ─────────────────────────────────────────────
            sheet.createRow(rowIdx++);

            // ── Row 2 : Note ─────────────────────────────────────────────────────
            Row noteRow = sheet.createRow(rowIdx++);
            noteRow.setHeightInPoints(16);
            Cell noteCell = noteRow.createCell(COL_TEAM);
            noteCell.setCellValue("1. Data Upload Schedule: All data must be uploaded on the 25th of every month.");
            noteCell.setCellStyle(noteStyle);
            sheet.addMergedRegion(new CellRangeAddress(2, 2, COL_TEAM, TOTAL_COLS - 1));

            // ── Row 3 : Header ───────────────────────────────────────────────────
            Row headerRow = sheet.createRow(rowIdx++);
            headerRow.setHeightInPoints(18);
            String[] headers = {
                    "VNB Team", "Project Name", "Project Code",
                    "Employee Name", "Employee ID", "Employee Status",
                    "Project Role", "Working Scope",
                    "C1", "C2", "C3", "C4", "C5"
            };
            for (int i = 0; i < headers.length; i++) {
                Cell cell = headerRow.createCell(i);
                cell.setCellValue(headers[i]);
                cell.setCellStyle(headerStyle);
            }

            // ── Data rows ────────────────────────────────────────────────────────
            for (WorkloadReportResponse team : reportData) {
                int teamStartRow = rowIdx;
                int teamRowCount = 0;

                for (ProjectWorkloadDetail project : team.getProjects()) {
                    int projectStartRow = rowIdx;
                    int projectRowCount = 0;

                    for (PositionWorkloadDetail position : project.getPositions()) {
                        for (EmployeeWorkloadDetail emp : position.getEmployees()) {
                            Row row = sheet.createRow(rowIdx++);
                            row.setHeightInPoints(16);

                            // Team / Project columns – filled later after we know span
                            createCell(row, COL_TEAM, "",        mergedStyle);
                            createCell(row, COL_PROJECT, "",     mergedStyle);
                            createCell(row, COL_PROJECT_CODE, "", mergedStyle);

                            createCell(row, COL_EMP_NAME,   emp.getEmployeeName(),   dataStyle);
                            createCell(row, COL_EMP_ID,     emp.getRawEmployeeId(),  dataStyle);
                            createCell(row, COL_EMP_STATUS, emp.getEmployeeStatus(), dataStyle);
                            createCell(row, COL_ROLE,       emp.getProjectRole(),    dataStyle);
                            createCell(row, COL_SCOPE,      emp.getWorkingScope(),   dataStyle);

                            createNumberCell(row, COL_C1, emp.getC1(), numberStyle);
                            createNumberCell(row, COL_C2, emp.getC2(), numberStyle);
                            createNumberCell(row, COL_C3, emp.getC3(), numberStyle);
                            createNumberCell(row, COL_C4, emp.getC4(), numberStyle);
                            createNumberCell(row, COL_C5, emp.getC5(), numberStyle);

                            projectRowCount++;
                            teamRowCount++;
                        }
                    }

                    // Merge project columns across all rows belonging to this project
                    int projectEndRow = projectStartRow + projectRowCount - 1;
                    if (projectRowCount > 0) {
                        // Fill the first row of the project group with project data
                        sheet.getRow(projectStartRow).getCell(COL_PROJECT)
                                .setCellValue(project.getProjectName());
                        sheet.getRow(projectStartRow).getCell(COL_PROJECT_CODE)
                                .setCellValue(project.getProjectCode());

                        if (projectRowCount > 1) {
                            mergeIfNeeded(sheet, projectStartRow, projectEndRow, COL_PROJECT);
                            mergeIfNeeded(sheet, projectStartRow, projectEndRow, COL_PROJECT_CODE);
                        }
                    }
                }

                // Merge team column across all rows belonging to this team
                int teamEndRow = teamStartRow + teamRowCount - 1;
                if (teamRowCount > 0) {
                    sheet.getRow(teamStartRow).getCell(COL_TEAM)
                            .setCellValue(team.getTeamName());

                    if (teamRowCount > 1) {
                        mergeIfNeeded(sheet, teamStartRow, teamEndRow, COL_TEAM);
                    }
                }
            }

            // ── Column widths ────────────────────────────────────────────────────
            sheet.setColumnWidth(COL_TEAM,         6000);
            sheet.setColumnWidth(COL_PROJECT,       8000);
            sheet.setColumnWidth(COL_PROJECT_CODE,  4000);
            sheet.setColumnWidth(COL_EMP_NAME,      6000);
            sheet.setColumnWidth(COL_EMP_ID,        4000);
            sheet.setColumnWidth(COL_EMP_STATUS,    4000);
            sheet.setColumnWidth(COL_ROLE,          4500);
            sheet.setColumnWidth(COL_SCOPE,         4500);
            sheet.setColumnWidth(COL_C1,            1800);
            sheet.setColumnWidth(COL_C2,            1800);
            sheet.setColumnWidth(COL_C3,            1800);
            sheet.setColumnWidth(COL_C4,            1800);
            sheet.setColumnWidth(COL_C5,            1800);

            workbook.write(out);
            return out.toByteArray();
        }
    }

    // ── helpers ─────────────────────────────────────────────────────────────────

    private static void mergeIfNeeded(XSSFSheet sheet, int firstRow, int lastRow, int col) {
        if (firstRow < lastRow) {
            sheet.addMergedRegion(new CellRangeAddress(firstRow, lastRow, col, col));
            // Apply style to all cells in the merged region so border stays visible
            CellStyle style = sheet.getRow(firstRow).getCell(col).getCellStyle();
            for (int r = firstRow + 1; r <= lastRow; r++) {
                Cell c = sheet.getRow(r).getCell(col);
                if (c != null) c.setCellStyle(style);
            }
        }
    }

    private static void createCell(Row row, int col, String value, CellStyle style) {
        Cell cell = row.createCell(col);
        cell.setCellValue(value != null ? value : "");
        cell.setCellStyle(style);
    }

    private static void createNumberCell(Row row, int col, Long value, CellStyle style) {
        Cell cell = row.createCell(col);
        if (value != null) cell.setCellValue(value);
        cell.setCellStyle(style);
    }

    // ── style factories ──────────────────────────────────────────────────────────

    private static CellStyle createTitleStyle(XSSFWorkbook wb) {
        XSSFCellStyle style = wb.createCellStyle();
        XSSFFont font = wb.createFont();
        font.setBold(true);
        font.setFontHeightInPoints((short) 14);
        style.setFont(font);
        style.setAlignment(HorizontalAlignment.LEFT);
        style.setVerticalAlignment(VerticalAlignment.CENTER);
        return style;
    }

    private static CellStyle createNoteStyle(XSSFWorkbook wb) {
        XSSFCellStyle style = wb.createCellStyle();
        XSSFFont font = wb.createFont();
        font.setBold(true);
        font.setFontHeightInPoints((short) 10);
        style.setFont(font);
        style.setAlignment(HorizontalAlignment.LEFT);
        style.setVerticalAlignment(VerticalAlignment.CENTER);
        return style;
    }

    private static CellStyle createHeaderStyle(XSSFWorkbook wb) {
        XSSFCellStyle style = wb.createCellStyle();
        XSSFFont font = wb.createFont();
        font.setBold(true);
        font.setFontHeightInPoints((short) 10);
        font.setColor(IndexedColors.BLACK.getIndex());
        style.setFont(font);
        style.setFillForegroundColor(new XSSFColor(new byte[]{(byte) 255, (byte) 255, (byte) 0}, null)); // Yellow
        style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        style.setAlignment(HorizontalAlignment.CENTER);
        style.setVerticalAlignment(VerticalAlignment.CENTER);
        style.setWrapText(true);
        setBorder(style);
        return style;
    }

    private static CellStyle createDataStyle(XSSFWorkbook wb) {
        XSSFCellStyle style = wb.createCellStyle();
        XSSFFont font = wb.createFont();
        font.setFontHeightInPoints((short) 10);
        style.setFont(font);
        style.setAlignment(HorizontalAlignment.LEFT);
        style.setVerticalAlignment(VerticalAlignment.CENTER);
        style.setWrapText(false);
        setBorder(style);
        return style;
    }

    private static CellStyle createMergedDataStyle(XSSFWorkbook wb) {
        XSSFCellStyle style = wb.createCellStyle();
        XSSFFont font = wb.createFont();
        font.setFontHeightInPoints((short) 10);
        style.setFont(font);
        style.setAlignment(HorizontalAlignment.LEFT);
        style.setVerticalAlignment(VerticalAlignment.CENTER);
        style.setWrapText(false);
        setBorder(style);
        return style;
    }

    private static CellStyle createNumberStyle(XSSFWorkbook wb) {
        XSSFCellStyle style = wb.createCellStyle();
        XSSFFont font = wb.createFont();
        font.setFontHeightInPoints((short) 10);
        style.setFont(font);
        style.setAlignment(HorizontalAlignment.RIGHT);
        style.setVerticalAlignment(VerticalAlignment.CENTER);
        setBorder(style);
        return style;
    }

    private static void setBorder(XSSFCellStyle style) {
        style.setBorderTop(BorderStyle.THIN);
        style.setBorderBottom(BorderStyle.THIN);
        style.setBorderLeft(BorderStyle.THIN);
        style.setBorderRight(BorderStyle.THIN);
    }
}
