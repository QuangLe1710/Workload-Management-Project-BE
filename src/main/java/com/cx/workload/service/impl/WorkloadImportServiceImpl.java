package com.cx.workload.service.impl;

import com.cx.workload.config.exception.InvalidException;
import com.cx.workload.config.exception.ResourceNotFoundException;
import com.cx.workload.config.exception.WorkloadException;
import com.cx.workload.controller.base.MessageUtils;
import com.cx.workload.domain.dto.WorkloadImportItemDTO;
import com.cx.workload.entity.Employee;
import com.cx.workload.entity.MasterSetting;
import com.cx.workload.entity.Project;
import com.cx.workload.entity.Task;
import com.cx.workload.mapper.*;
import com.cx.workload.service.WorkloadImportService;
import com.cx.workload.utils.constants.MasterSettingConstants;
import com.cx.workload.utils.constants.MessageConstants;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static com.cx.workload.utils.DatetimeUtils.parseLocalDate;
import static com.cx.workload.utils.ImportExcelUtils.*;

@Slf4j
@Service
@RequiredArgsConstructor
public class WorkloadImportServiceImpl implements WorkloadImportService {

    private final WorkloadImportMapper workloadImportMapper;
    private final ProjectMapper projectMapper;
    private final EmployeeMapper employeeMapper;
    private final EmployeeProjectMapper employeeProjectMapper;
    private final MasterSettingMapper masterSettingMapper;

    private static final Pattern EMPLOYEE_ID_PATTERN = Pattern.compile("\\((.*?)\\)");

    // Helper class to store column positions
    private static class ColumnIndices {
        int reqNo = -1, title = -1, desc = -1, pic = -1;
        int complexity = -1, reqType = -1, dueDate = -1, startDate = -1, endDate = -1;

        boolean isHeaderFound() {
            return reqNo != -1 && pic != -1;
        }
    }

    @Override
    @Transactional(noRollbackFor = InvalidException.class)
    public List<WorkloadImportItemDTO> importWorkloadExcel(MultipartFile file) {

        validateFile(file);

        log.info("START READING EXCEL FILE: {}", file.getOriginalFilename());

        List<WorkloadImportItemDTO> dtoList = parseExcelToDtoList(file);

        if (!dtoList.isEmpty()) {
            saveWorkloadsToDatabase(dtoList);
        } else {
            throw new InvalidException(
                    MessageConstants.WORKLOADIMPORT.VALIDATION_FILE_IMPORT_EMPTY.code(),
                    MessageConstants.WORKLOADIMPORT.VALIDATION_FILE_IMPORT_EMPTY.messageCode()
            );
        }

        return dtoList;
    }

    /**
     * Main function for reading Excel: Manages file opening flow and loops through sheets.
     */
    private List<WorkloadImportItemDTO> parseExcelToDtoList(MultipartFile file) {
        List<WorkloadImportItemDTO> dtoList = new ArrayList<>();

        try (InputStream is = file.getInputStream();
             Workbook workbook = WorkbookFactory.create(is)) {

            int numberOfSheets = workbook.getNumberOfSheets();
            String originalFilename = file.getOriginalFilename();
            String fileNameWithoutExt = originalFilename != null ? originalFilename.replaceFirst("[.][^.]+$", "") : "Unknown";

            for (int i = 0; i < numberOfSheets; i++) {
                Sheet sheet = workbook.getSheetAt(i);
                // Logic to determine project name based on number of sheets
                String rawName = (numberOfSheets == 1) ? fileNameWithoutExt : sheet.getSheetName().trim();

                String[] projectInfo = extractProjectInfo(rawName);

                String projectCode = projectInfo[0];
                String projectName = projectInfo[1];

                // Call the function to process each sheet separately
                processSheet(sheet, projectCode, projectName, dtoList);
            }
            log.info("FILE READ COMPLETE. Extracted {} records.", dtoList.size());

        } catch (InvalidException ie) {
            throw ie;
        } catch (Exception e) {
            log.error("Error when reading Excel file: {}", e.getMessage(), e);
            throw new WorkloadException(
                    MessageConstants.WORKLOADIMPORT.IMPORT_FAILED.code(),
                    MessageConstants.WORKLOADIMPORT.IMPORT_FAILED.messageCode()
            );
        }

        return dtoList;
    }

    /**
     * Handling logic within a single sheet: Finding headers and mapping data.
     */
    private void processSheet(Sheet sheet, String projectCode, String projectName, List<WorkloadImportItemDTO> dtoList) {
        ColumnIndices indices = new ColumnIndices();
        boolean headerFound = false;

        for (Row row : sheet) {

            // Ignore hidden rows in Excel
            if (row.getZeroHeight()) {
                continue;
            }

            // If the header isn't found, scan this line to see if it's the header.
            if (!headerFound) {
                headerFound = detectHeaderColumns(row, indices);
                continue;
            }

            // If a header is already present, proceed with data mapping.
            WorkloadImportItemDTO dto = mapRowToDto(row, indices, projectCode, projectName);
            // Only add to the list if dto is not null AND has an EndDate
            if (dto != null) {
                dtoList.add(dto);
            }
        }
    }

    /**
     * Column identification logic based on header name
     */
    private boolean detectHeaderColumns(Row row, ColumnIndices indices) {
        for (Cell cell : row) {
            String cellValue = getCellValueAsString(cell).trim().toLowerCase();

            if (cellValue.contains("request number")) indices.reqNo = cell.getColumnIndex();
            else if (cellValue.contains("request title") || cellValue.equals("title"))
                indices.title = cell.getColumnIndex();
            else if (cellValue.contains("short description")) indices.desc = cell.getColumnIndex();
            else if (cellValue.contains("gdc pic") || cellValue.equals("pic")) indices.pic = cell.getColumnIndex();
            else if (cellValue.contains("complexity")) indices.complexity = cell.getColumnIndex();
            else if (cellValue.contains("req. type") || cellValue.contains("req type"))
                indices.reqType = cell.getColumnIndex();
            else if (cellValue.contains("due date")) indices.dueDate = cell.getColumnIndex();
            else if (cellValue.contains("start date")) indices.startDate = cell.getColumnIndex();
            else if (cellValue.contains("end date")) indices.endDate = cell.getColumnIndex();
        }
        return indices.isHeaderFound();
    }

    /**
     * Logic to convert a single Excel row into a DTO object.
     */
    private WorkloadImportItemDTO mapRowToDto(Row row, ColumnIndices indices, String projectCode, String projectName) {
        String reqNoVal = (indices.reqNo != -1) ? getCellValueAsString(row.getCell(indices.reqNo)) : "";
        String picVal = (indices.pic != -1) ? getCellValueAsString(row.getCell(indices.pic)) : "";

        if (reqNoVal.isEmpty() && picVal.isEmpty()) {
            return null;
        }

        WorkloadImportItemDTO dto = new WorkloadImportItemDTO();
        dto.setRowNum(row.getRowNum() + 1);
        dto.setProjectCode(projectCode);
        dto.setProjectName(projectName);
        dto.setRequestNumber(reqNoVal);
        dto.setGdcPic(picVal);
        dto.setRequestTitle((indices.title != -1) ? getCellValueAsString(row.getCell(indices.title)) : "");
        dto.setShortDescription((indices.desc != -1) ? getCellValueAsString(row.getCell(indices.desc)) : "");
        dto.setComplexity((indices.complexity != -1) ? getCellValueAsString(row.getCell(indices.complexity)) : "");
        dto.setReqType((indices.reqType != -1) ? getCellValueAsString(row.getCell(indices.reqType)) : "");
        try {
            dto.setDueDate((indices.dueDate != -1) ? parseLocalDate(row.getCell(indices.dueDate)) : null);
            dto.setStartDate((indices.startDate != -1) ? parseLocalDate(row.getCell(indices.startDate)) : null);
            dto.setEndDate((indices.endDate != -1) ? parseLocalDate(row.getCell(indices.endDate)) : null);
        } catch (IllegalArgumentException e) {
            // Caught an error -> Set the flag and SAVE the invalid value to DTO
            dto.setHasDateFormatError(true);
            dto.setInvalidDateValue(e.getMessage());
        } catch (Exception e) {
            dto.setHasDateFormatError(true);
        }

        return dto;
    }

    /**
     * Logic connect DB & Save
     */
    private void saveWorkloadsToDatabase(List<WorkloadImportItemDTO> dtoList) {
        List<Task> tasksToInsert = new ArrayList<>();

        Map<String, Long> projectCache = new HashMap<>();
        Map<String, Long> employeeCache = new HashMap<>();
        Set<String> employeeProjectCache = new HashSet<>();

        Map<String, List<WorkloadImportItemDTO>> missingProjects = new HashMap<>();
        Map<String, List<WorkloadImportItemDTO>> missingEmployees = new HashMap<>();
        Map<String, List<WorkloadImportItemDTO>> invalidPicFormats = new HashMap<>();
        List<WorkloadImportItemDTO> missingRequestNumbers = new ArrayList<>();

        // List containing DTOs with duplicate code errors
        List<WorkloadImportItemDTO> duplicateRequestNumbers = new ArrayList<>();

        // Set used to track codes that have already appeared
        Set<String> processedRequestNumbers = new HashSet<>();

        List<WorkloadImportItemDTO> invalidDateFormats = new ArrayList<>();

        List<WorkloadImportItemDTO> missingEndDates = new ArrayList<>();

        List<WorkloadImportItemDTO> successfulItems = new ArrayList<>();

        for (WorkloadImportItemDTO dto : dtoList) {
            boolean hasErrorInRow = false;

            if (dto.isHasDateFormatError()) {
                invalidDateFormats.add(dto);
                hasErrorInRow = true;
            }

            else if (dto.getEndDate() == null) {
                missingEndDates.add(dto);
                hasErrorInRow = true;
            }

            // 1. Check for missing Request Number
            if (dto.getRequestNumber() == null || dto.getRequestNumber().trim().isEmpty()) {
                missingRequestNumbers.add(dto);
                hasErrorInRow = true;
            } else {
                // 2. CHECK DUPLICATES: If this code is already in the Set, add() will return false
                if (!processedRequestNumbers.add(dto.getRequestNumber())) {
                    duplicateRequestNumbers.add(dto);
                    hasErrorInRow = true;
                }
            }

            Long projectId = resolveProjectId(dto, projectCache, missingProjects);
            if (projectId == null) hasErrorInRow = true;

            Long employeeDbId = null;
            if (dto.getGdcPic() != null && !dto.getGdcPic().trim().isEmpty()) {
                employeeDbId = resolveEmployeeId(dto, employeeCache, missingEmployees, invalidPicFormats);
                if (employeeDbId == null) hasErrorInRow = true;
            }

            if (!hasErrorInRow && employeeDbId != null && projectId != null) {
                mapEmployeeToProject(employeeDbId, projectId, employeeProjectCache);
            }

            if (!hasErrorInRow) {
                Task task = buildTaskFromDto(dto, projectId, employeeDbId);
                tasksToInsert.add(task);
                successfulItems.add(dto);
            }
        }

        if (!tasksToInsert.isEmpty()) {
            insertTasksWithCutoffDate(tasksToInsert);
            log.info("Successfully saved {} records to the tasks table.", tasksToInsert.size());
        }

        handleAndThrowImportErrors(missingProjects, missingEmployees, invalidPicFormats, missingRequestNumbers, duplicateRequestNumbers, invalidDateFormats, missingEndDates, successfulItems);
    }

    private Long resolveProjectId(WorkloadImportItemDTO dto, Map<String, Long> cache, Map<String, List<WorkloadImportItemDTO>> missingErrors) {
        String key = (dto.getProjectCode() != null && !dto.getProjectCode().trim().isEmpty())
                ? dto.getProjectCode() : dto.getProjectName();

        if (cache.containsKey(key)) {
            return cache.get(key);
        }

        Optional<Long> existingId;
        if (dto.getProjectCode() != null && !dto.getProjectCode().trim().isEmpty()) {
            existingId = projectMapper.findByCode(dto.getProjectCode()).map(Project::getId);
        } else {
            existingId = projectMapper.findIdByName(dto.getProjectName());
        }

        if (existingId.isPresent()) {
            cache.put(key, existingId.get());
            return existingId.get();
        } else {
            missingErrors.computeIfAbsent(key, k -> new ArrayList<>()).add(dto); // Add DTO
            return null;
        }
    }

    private Long resolveEmployeeId(WorkloadImportItemDTO dto, Map<String, Long> cache,
                                   Map<String, List<WorkloadImportItemDTO>> missingErrors,
                                   Map<String, List<WorkloadImportItemDTO>> formatErrors) {
        String picRaw = dto.getGdcPic().trim();

        if (cache.containsKey(picRaw)) {
            return cache.get(picRaw); // Return Long ID directly
        }

        Matcher matcher = EMPLOYEE_ID_PATTERN.matcher(picRaw);
        if (matcher.find()) {
            try {
                String empStrId = matcher.group(1).trim();
                Optional<Employee> existingEmployee = employeeMapper.findByEmployeeId(empStrId);

                if (existingEmployee.isPresent()) {
                    Long dbId = existingEmployee.get().getId(); // Get ID from DB
                    cache.put(picRaw, dbId);
                    return dbId;
                } else {
                    missingErrors.computeIfAbsent(picRaw, k -> new ArrayList<>()).add(dto);
                    return null;
                }
            } catch (NumberFormatException e) {
                formatErrors.computeIfAbsent(picRaw, k -> new ArrayList<>()).add(dto);
                return null;
            }
        } else {
            formatErrors.computeIfAbsent(picRaw, k -> new ArrayList<>()).add(dto);
            return null;
        }
    }

    private void mapEmployeeToProject(Long employeeDbId, Long projectId, Set<String> cache) {
        String relationKey = employeeDbId + "_" + projectId;
        if (!cache.contains(relationKey)) {
            employeeProjectMapper.insertEmployeeProject(employeeDbId, projectId);
            cache.add(relationKey);
        }
    }

    private Task buildTaskFromDto(WorkloadImportItemDTO dto, Long projectId, Long employeeDbId) {
        Task task = new Task();
        task.setProjectId(projectId);
        task.setEmployeeId(employeeDbId); // Assign directly, no need to query
        task.setCode(dto.getRequestNumber());
        task.setTitle(dto.getRequestTitle());
        task.setShortDescription(dto.getShortDescription());
        task.setRequestType(dto.getReqType());
        task.setPoint(convertComplexityToPoint(dto.getComplexity()));

        task.setStartDate(dto.getStartDate() != null ? dto.getStartDate().atStartOfDay() : null);
        task.setDueDate(dto.getDueDate() != null ? dto.getDueDate().atStartOfDay() : null);

        if (dto.getEndDate() != null) {
            task.setCompleteDate(dto.getEndDate().atStartOfDay());
        }

        task.preInsert();
        return task;
    }

    private void handleAndThrowImportErrors(Map<String, List<WorkloadImportItemDTO>> missingProjects,
                                            Map<String, List<WorkloadImportItemDTO>> missingEmployees,
                                            Map<String, List<WorkloadImportItemDTO>> invalidPicFormats,
                                            List<WorkloadImportItemDTO> missingRequestNumbers,
                                            List<WorkloadImportItemDTO> duplicateRequestNumbers,
                                            List<WorkloadImportItemDTO> invalidDateFormats,
                                            List<WorkloadImportItemDTO> missingEndDates,
                                            List<WorkloadImportItemDTO> successfulItems) {

        if (missingProjects.isEmpty()
                && missingEmployees.isEmpty()
                && invalidPicFormats.isEmpty()
                && missingRequestNumbers.isEmpty()
                && duplicateRequestNumbers.isEmpty()
                && invalidDateFormats.isEmpty()
                && missingEndDates.isEmpty()) {
            return;
        }

        // Integrate Project Code into Record directly
        record ImportError(int row, String projectCode, String message) {}
        List<ImportError> tempErrors = new ArrayList<>();

        // 1. Missing project error (Loop through Key, set row = 0 to push to the top and avoid duplication)
        missingProjects.forEach((val, dtos) -> {
            String detailMsg = MessageUtils.getMessage(MessageConstants.WORKLOADIMPORT.MISSING_PROJECTS, new Object[]{val});
            tempErrors.add(new ImportError(0, val, detailMsg));
        });

        // 2. Employee not found error (Loop through each dto row)
        missingEmployees.forEach((val, dtos) ->
                dtos.forEach(dto -> {
                    String detailMsg = MessageUtils.getMessage(MessageConstants.WORKLOADIMPORT.MISSING_EMPLOYEES, new Object[]{val});
                    tempErrors.add(new ImportError(dto.getRowNum(), dto.getProjectCode(), detailMsg));
                })
        );

        invalidPicFormats.forEach((val, dtos) ->
                dtos.forEach(dto -> {
                    String detailMsg = MessageUtils.getMessage(
                            MessageConstants.WORKLOADIMPORT.PIC_COLUMN_EXCEL_FILE_INVALID.messageCode(),
                            new Object[]{val}
                    );
                    tempErrors.add(new ImportError(dto.getRowNum(), dto.getProjectCode(), detailMsg));
                })
        );

        missingRequestNumbers.forEach(dto -> {
            // Remember to use MessageUtils for i18n synchronization
            String msg = MessageUtils.getMessage(MessageConstants.WORKLOADIMPORT.VALIDATION_REQUEST_NUMBER_REQUIRED.messageCode(), null);
            tempErrors.add(new ImportError(dto.getRowNum(), dto.getProjectCode(), msg));
        });

        // ADDED: Handle duplicate Request Number error
        duplicateRequestNumbers.forEach(dto -> {
            String msg = MessageUtils.getMessage(
                    MessageConstants.WORKLOADIMPORT.VALIDATION_REQUEST_NUMBER_DUPLICATE,
                    new Object[]{dto.getRequestNumber()}
            );
            tempErrors.add(new ImportError(dto.getRowNum(), dto.getProjectCode(), msg));
        });

        invalidDateFormats.forEach(dto -> {
            String msg = MessageUtils.getMessage(
                    MessageConstants.WORKLOADIMPORT.VALIDATION_DATE_FORMAT,
                    new Object[]{dto.getInvalidDateValue()}
            );
            tempErrors.add(new ImportError(dto.getRowNum(), dto.getProjectCode(), msg));
        });
        missingEndDates.forEach(dto -> {
            // Note: You need to add a VALIDATION_END_DATE_REQUIRED variable to your MessageConstants class
            String msg = MessageUtils.getMessage(
                    MessageConstants.WORKLOADIMPORT.VALIDATION_END_DATE_REQUIRED,
                    null
            );
            // If there is no constant yet, you can pass the string "The End Date column cannot be empty" directly into msg temporarily.
            tempErrors.add(new ImportError(dto.getRowNum(), dto.getProjectCode(), msg));
        });

        // Sort by row number (Project errors with row=0 will automatically float to the top)
        tempErrors.sort(Comparator.comparingInt(ImportError::row));

        // 2. OPTIMIZATION HERE: Handle message display
        List<String> formattedErrors = tempErrors.stream()
                .map(err -> {
                    // If it is a non-existent project error (already set row = 0), return a concise message
                    if (err.row() == 0) {
                        return err.message() + ".";
                    }

                    // The remaining errors use MessageUtils to format
                    String proj = (err.projectCode() != null && !err.projectCode().trim().isEmpty())
                            ? err.projectCode()
                            : MessageUtils.getMessage(MessageConstants.WORKLOADIMPORT.UNKNOWN_PROJECT);

                    return MessageUtils.getMessage(
                            MessageConstants.WORKLOADIMPORT.ERROR_IMPORT_ROW,
                            new Object[]{proj, err.row(), err.message()}
                    );
                })
                .toList();

        // CREATE SUCCESS MESSAGE (Multilingual)
        List<String> formattedSuccess = successfulItems.stream()
                .map(dto -> {
                    String proj = (dto.getProjectCode() != null && !dto.getProjectCode().trim().isEmpty())
                            ? dto.getProjectCode()
                            : dto.getProjectName();
                    return MessageUtils.getMessage(
                            MessageConstants.WORKLOADIMPORT.SUCCESS_IMPORT_ROW,
                            new Object[]{proj, dto.getRowNum(), dto.getRequestNumber()}
                    );
                })
                .toList();

        // PACKAGE DATA
        Map<String, Object> errorData = new HashMap<>();

        // DIRECTLY attach the list to the Map instead of creating an additional sub-Map containing "items"
        errorData.put("successDetails", formattedSuccess);
        errorData.put("errorDetails", formattedErrors);

        InvalidException ex = new InvalidException(
                MessageConstants.WORKLOADIMPORT.IMPORT_DATA_NOT_FOUND.code(),
                MessageConstants.WORKLOADIMPORT.IMPORT_DATA_NOT_FOUND.messageCode()
        );
        ex.setErrorData(errorData); // set data to Exception
        throw ex;
    }

    private void validateFile(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new InvalidException(
                    MessageConstants.WORKLOADIMPORT.VALIDATION_FILE_IMPORT_EMPTY.code(),
                    MessageConstants.WORKLOADIMPORT.VALIDATION_FILE_IMPORT_EMPTY.messageCode()
            );
        }

        String fileName = file.getOriginalFilename();
        if (fileName == null || !(fileName.toLowerCase().endsWith(".xlsx") || fileName.toLowerCase().endsWith(".xls"))) {
            throw new InvalidException(
                    MessageConstants.WORKLOADIMPORT.FILE_FORMAT_INVALID.code(),
                    MessageConstants.WORKLOADIMPORT.FILE_FORMAT_INVALID.messageCode()
            );
        }
    }

    public void insertTasksWithCutoffDate(List<Task> tasksToInsert) {
        if (tasksToInsert == null || tasksToInsert.isEmpty()) {
            return;
        }

        var settings = masterSettingMapper.findByGroupCode(
                MasterSettingConstants.GroupCode.SYSTEM_CONFIG,
                MasterSettingConstants.Code.CUTOFF_DAY
        );

        if (settings == null || settings.isEmpty()) {
            throw new InvalidException(
                    MessageConstants.MASTER_SETTING.CODE_NOT_FOUND.code(),
                    MessageConstants.MASTER_SETTING.CODE_NOT_FOUND.messageCode()
            );
        }

        MasterSetting setting = settings.getFirst();
        int cutoffDay = Integer.parseInt(setting.getValue().trim());
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime cutoffDate;

        if (now.getDayOfMonth() <= cutoffDay) {
            // Go back to 1 month ago
            LocalDateTime lastMonth = now.minusMonths(1);
            // If cutoffDay (E.g.: 31) is greater than the actual number of days in the previous month (E.g.: February has 28 days)
            // -> Get the maximum number of days for that month (28)
            int validDay = Math.min(cutoffDay, lastMonth.toLocalDate().lengthOfMonth());
            cutoffDate = lastMonth.withDayOfMonth(validDay).with(LocalTime.MIN);
        } else {
            // Similar for the current month
            int validDay = Math.min(cutoffDay, now.toLocalDate().lengthOfMonth());
            cutoffDate = now.withDayOfMonth(validDay).with(LocalTime.MIN).plusNanos(1);
        }

        workloadImportMapper.insertTasks(tasksToInsert, cutoffDate);
    }

}