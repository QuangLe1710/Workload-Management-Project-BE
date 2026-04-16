package com.cx.workload.service.impl;

import com.cx.workload.config.exception.InvalidException;
import com.cx.workload.config.exception.ResourceNotFoundException;
import com.cx.workload.config.exception.WorkloadException;
import com.cx.workload.controller.base.MessageUtils;
import com.cx.workload.controller.base.PageResponse;
import com.cx.workload.domain.request.EmployeeCreateRequest;
import com.cx.workload.domain.request.EmployeeDetailRequest;
import com.cx.workload.domain.request.EmployeeUpdateRequest;
import com.cx.workload.domain.request.GetAllEmployeeRequest;
import com.cx.workload.domain.response.EmployeeDetailResponse;
import com.cx.workload.domain.response.EmployeeResponse;
import com.cx.workload.entity.Employee;
import com.cx.workload.entity.Position;
import com.cx.workload.mapper.*;
import com.cx.workload.service.EmployeeService;
import com.cx.workload.utils.PaginationUtils;
import com.cx.workload.utils.SecurityUtils;
import com.cx.workload.utils.constants.CommonConstants;
import com.cx.workload.utils.constants.MessageConstants;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.ss.usermodel.Cell;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import com.cx.workload.config.exception.SecurityException;

import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

import static com.cx.workload.utils.MaskIdUtils.maskEmployeeId;

@Slf4j
@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeMapper employeeMapper;
    private final PositionMapper positionMapper;
    private final TeamMapper teamMapper;
    private final EmployeeProjectMapper employeeProjectMapper;
    private final TaskMapper taskMapper;

    private static final int OPTION_WRONG_ID = 1;
    private static final int OPTION_WRONG_NAME = 2;
    private static final int OPTION_WRONG_POSITION = 3;

    private static final String HEADER_ID = "Employee ID";
    private static final String HEADER_NAME = "Employee Name";
    private static final String HEADER_POSITION = "Position";

    @Override
    public PageResponse<EmployeeResponse> getEmployees(GetAllEmployeeRequest getAllEmployeeRequest) {

        if (!SecurityUtils.isAdmin() && !SecurityUtils.isTeamLeader()) {
            throw new SecurityException(MessageConstants.AUTHENTICATION.FORBIDDEN);
        }

        if (SecurityUtils.isTeamLeader()) {
            getAllEmployeeRequest.setTeamId(SecurityUtils.getCurrentTeamId());
        }

        int totalElements = employeeMapper.count(getAllEmployeeRequest);

        List<Employee> rawEmployees = employeeMapper.findAll(getAllEmployeeRequest);
        List<EmployeeResponse> employeeResponses = rawEmployees.stream()
                .map(employee -> EmployeeResponse.builder()
                        .id(employee.getId())
                        .fullName(employee.getFullName())
                        .positionId(employee.getPosition() != null ? employee.getPosition().getId() : null)
                        .positionCode(employee.getPosition() != null ? employee.getPosition().getCode() : null)
                        .positionName(employee.getPosition() != null ? employee.getPosition().getName() : null)
                        .employeeId(maskEmployeeId(employee.getEmployeeId()))
                        .teamId(employee.getTeam() != null ? employee.getTeam().getId() : null)
                        .teamCode(employee.getTeam() != null ? employee.getTeam().getCode() : null)
                        .teamName(employee.getTeam() != null ? employee.getTeam().getName() : null)
                        .teamDescription(employee.getTeam() != null ? employee.getTeam().getDescription() : null)
                        .build())
                .toList();
        return new PageResponse<>(
                employeeResponses,
                totalElements,
                PaginationUtils.calculateTotalPages(totalElements, getAllEmployeeRequest.getSize())
        );
    }

    @Override
    public EmployeeResponse getDetail(Long Id) {
        var employee = getIdOrThrow(Id);
        if (SecurityUtils.isTeamLeader()) {
            SecurityUtils.canAccessTeam(employee.getTeamId());
        }
        return EmployeeResponse.builder()
                .id(employee.getId())
                .fullName(employee.getFullName())
                .employeeId(maskEmployeeId(employee.getEmployeeId()))
                .positionId(employee.getPosition() != null ? employee.getPosition().getId() : null)
                .positionCode(employee.getPosition() != null ? employee.getPosition().getCode() : null)
                .positionName(employee.getPosition() != null ? employee.getPosition().getName() : null)
                .teamId(employee.getTeam() != null ? employee.getTeam().getId() : null)
                .teamCode(employee.getTeam() != null ? employee.getTeam().getCode() : null)
                .teamName(employee.getTeam() != null ? employee.getTeam().getName() : null)
                .teamDescription(employee.getTeam() != null ? employee.getTeam().getDescription() : null)
                .build();
    }

    @Override
    public EmployeeDetailResponse getDetailWorkload(Long id, EmployeeDetailRequest employeeDetailRequest) {
        var employee = getIdOrThrow(id);
        if (SecurityUtils.isTeamLeader()) {
            SecurityUtils.canAccessTeam(employee.getTeamId());
        }

        LocalDateTime startDate = employeeDetailRequest.getStartDate();
        LocalDateTime endDate = employeeDetailRequest.getEndDate();

        if (startDate == null && endDate == null) {
            LocalDateTime now = LocalDateTime.now();
            startDate = LocalDateTime.of(now.getYear(), now.getMonth(), 25, 0, 0);
            endDate = startDate.plusMonths(1);
        }
        else if (startDate != null && endDate == null) {
            endDate = startDate.plusMonths(1);
        }
        else if (startDate == null && endDate != null) {
            startDate = endDate.minusMonths(1);
        }
        EmployeeDetailResponse emp = employeeMapper.findByIdWorkload(id, startDate, endDate);
        if (emp != null && emp.getEmployeeId() != null) {
            emp.setEmployeeId(maskEmployeeId(emp.getEmployeeId()));
        }

        return emp;
    }

    @Override
    @Transactional
    public void createEmployee(EmployeeCreateRequest employeeCreateRequest) {
        if (!SecurityUtils.isAdmin() && !SecurityUtils.isTeamLeader()) {
            throw new SecurityException(
                    MessageConstants.AUTHENTICATION.FORBIDDEN
            );
        }
        boolean isIdExisted = employeeMapper.findByEmployeeId(employeeCreateRequest.getEmployeeId()).isPresent();
        if (isIdExisted) {
            throw new InvalidException(
                    MessageConstants.EMPLOYEE.ID_EXISTS.code(),
                    MessageConstants.EMPLOYEE.ID_EXISTS.messageCode()
            );
        }
        checkPositionExistsOrThrow(employeeCreateRequest.getPositionId());

        Long finalTeamId;
        if (SecurityUtils.isAdmin()) {
            finalTeamId = employeeCreateRequest.getTeamId();
        } else {
            finalTeamId = SecurityUtils.getCurrentTeamId();
        }
        if (finalTeamId != null) {
            checkTeamExistsOrThrow(finalTeamId);
        }
        var employee = Employee.builder()
                .fullName(employeeCreateRequest.getFullName())
                .positionId(employeeCreateRequest.getPositionId())
                .employeeId(employeeCreateRequest.getEmployeeId())
                .teamId(finalTeamId)
                .build();

        employee.preInsert();
        employeeMapper.insertEmployee(employee);
    }

    @Override
    @Transactional
    public void updateEmployee(Long Id, EmployeeUpdateRequest employeeUpdateRequest) {
        if (!SecurityUtils.isAdmin() && !SecurityUtils.isTeamLeader()) {
            throw new SecurityException(
                    MessageConstants.AUTHENTICATION.FORBIDDEN
            );
        }

        Employee existingEmployee = employeeMapper.findById(Id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        MessageConstants.EMPLOYEE.NOT_FOUND.code(),
                        MessageConstants.EMPLOYEE.NOT_FOUND.messageCode()
                ));

        String newEmployeeIdStr = employeeUpdateRequest.getEmployeeId();

        if (newEmployeeIdStr != null
                && !newEmployeeIdStr.trim().isEmpty()
                && !newEmployeeIdStr.equals(existingEmployee.getEmployeeId())) {

            // Call the shared validation function
            validateEmployeeDependencies(Id, MessageConstants.EMPLOYEE.ACTION_CANNOT_UPDATE_ID);
        }

        checkPositionExistsOrThrow(employeeUpdateRequest.getPositionId());

        Long finalTeamId;
        if (SecurityUtils.isAdmin()) {
            finalTeamId = employeeUpdateRequest.getTeamId();
        } else {
            SecurityUtils.canAccessTeam(existingEmployee.getTeamId());
            finalTeamId = existingEmployee.getTeamId();
        }
        if (finalTeamId != null) {
            checkTeamExistsOrThrow(finalTeamId);
        }

        employeeMapper.updateEmployee(
                Id,
                employeeUpdateRequest.getFullName(),
                employeeUpdateRequest.getPositionId(),
                employeeUpdateRequest.getEmployeeId(),
                finalTeamId
        );
    }

    @Override
    @Transactional
    public void deleteEmployee(Long Id) {
        // Check if the employee exists
        getIdOrThrow(Id);

        // Check for any linked Projects or Tasks before deleting
        validateEmployeeDependencies(Id, MessageConstants.EMPLOYEE.ACTION_CANNOT_DELETE);

        // If the above validation passes (no exception thrown), proceed with deletion
        employeeMapper.deleteById(Id);
    }

    @Override
    @Transactional
    public String importEmployees(MultipartFile file, Long teamId) {
        validateImportFile(file);

        Map<String, Long> positionMap = loadPositionMap();
        StringBuilder errors = new StringBuilder();
        StringBuilder updates = new StringBuilder();
        List<Employee> validEmployees = new ArrayList<>();
        Map<Long, Employee> seenById = new HashMap<>();
        Map<Long, Integer> rowIndexByEmployeeId = new HashMap<>();

        try (InputStream inputStream = file.getInputStream();
             Workbook workbook = WorkbookFactory.create(inputStream)) {

            Sheet sheet = workbook.getSheetAt(0);
            DataFormatter formatter = new DataFormatter();

            validateImportHeader(sheet, formatter);

            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row == null) continue;
                parseEmployeeRow(row, i, formatter, positionMap, errors, validEmployees, seenById, rowIndexByEmployeeId);
            }

            // Detect rows that will update existing employees and whose fullName / positionId changed.
            appendUpdateWarnings(validEmployees, updates);

            employeeMapper.batchUpsertEmployees(validEmployees, teamId);

            if (!errors.isEmpty() || !updates.isEmpty()) {
                return MessageUtils.getMessage(MessageConstants.EMPLOYEE.VALIDATION_IMPORT_FAIL)
                        + ": \n "
                        + errors
                        + updates;
            }
            return MessageUtils.getMessage(MessageConstants.EMPLOYEE.SUCCESS_IMPORT_EMPLOYEE);
        } catch (IOException e) {
            throw new WorkloadException(400, e.getMessage());
        }
    }

    private void appendUpdateWarnings(List<Employee> validEmployees,
                                     StringBuilder updates) {
        if (validEmployees == null || validEmployees.isEmpty()) return;

        List<Long> ids = validEmployees.stream()
                .map(Employee::getId)
                .filter(Objects::nonNull)
                .distinct()
                .toList();
        if (ids.isEmpty()) return;

        Map<Long, Employee> originalsById = employeeMapper.findByIds(ids).stream()
                .filter(e -> e.getId() != null)
                .collect(Collectors.toMap(Employee::getId, e -> e, (a, b) -> a));

        Map<Long, String> positionNameById = positionMapper.findAll().stream()
                .filter(p -> p.getId() != null)
                .collect(Collectors.toMap(Position::getId, Position::getName, (a, b) -> a));

        for (Employee incoming : validEmployees) {
            if (incoming.getId() == null) continue;
            Employee original = originalsById.get(incoming.getId());
            if (original == null) continue; // insert, not update

            String originalName = original.getFullName() == null ? "" : original.getFullName().trim();
            String incomingName = incoming.getFullName() == null ? "" : incoming.getFullName().trim();
            boolean fullNameChanged = !Objects.equals(originalName, incomingName);
            boolean positionChanged = !Objects.equals(original.getPositionId(), incoming.getPositionId());

            if (fullNameChanged) {
                updates.append(MessageUtils.getMessage(
                                MessageConstants.EMPLOYEE.IMPORT_UPDATE_FULLNAME,
                                new Object[]{incoming.getId() + "", originalName, incomingName}))
                        .append("\n ");
            }

            if (positionChanged) {
                String oldPosName = positionNameById.getOrDefault(original.getPositionId(), "");
                String newPosName = positionNameById.getOrDefault(incoming.getPositionId(), "");
                updates.append(MessageUtils.getMessage(
                                MessageConstants.EMPLOYEE.IMPORT_UPDATE_POSITION,
                                new Object[]{incoming.getId() + "", oldPosName, newPosName}))
                        .append("\n ");
            }
        }
    }


    private void validateImportFile(MultipartFile file) {
        if (file == null || file.isEmpty()) return;
        String filename = file.getOriginalFilename();
        if (filename == null || (!filename.endsWith(".xls") && !filename.endsWith(".xlsx"))) {
            throwWrongFileTypeException();
        }
    }

    private Map<String, Long> loadPositionMap() {
        return positionMapper.findAll().stream()
                .collect(Collectors.toMap(
                        p -> p.getCode().toLowerCase(Locale.ROOT),
                        Position::getId,
                        (existing, duplicate) -> existing
                ));
    }

    private void validateImportHeader(Sheet sheet, DataFormatter formatter) {
        Row headerRow = sheet.getRow(0);
        if (headerRow == null) throwWrongFileTypeException();

        String h0 = formatter.formatCellValue(headerRow.getCell(0)).trim();
        String h1 = formatter.formatCellValue(headerRow.getCell(1)).trim();
        String h2 = formatter.formatCellValue(headerRow.getCell(2)).trim();

        if (!HEADER_ID.equals(h0) || !HEADER_NAME.equals(h1) || !HEADER_POSITION.equals(h2)) {
            throwWrongFileTypeException();
        }
    }

    private void parseEmployeeRow(Row row, int rowIndex, DataFormatter formatter,
                                  Map<String, Long> positionMap, StringBuilder errors,
                                  List<Employee> validEmployees, Map<Long, Employee> seenById,
                                  Map<Long, Integer> rowIndexByEmployeeId) {
        String rawId        = getCellAsString(row.getCell(0), formatter);
        String fullName     = getCellAsString(row.getCell(1), formatter);
        String positionText = getCellAsString(row.getCell(2), formatter);

        // skip completely blank rows
        if (isBlank(rawId) && isBlank(fullName) && isBlank(positionText)) return;

        boolean valid = true;
        long employeeId = 0;

        if (isBlank(rawId)) {
            errors.append(buildErrorMessage(rowIndex, OPTION_WRONG_ID));
            valid = false;
        } else {
            try {
                employeeId = Long.parseLong(rawId.trim());
            } catch (NumberFormatException e) {
                errors.append(buildErrorMessage(rowIndex, OPTION_WRONG_ID));
                valid = false;
            }
        }

        if (isBlank(fullName)) {
            errors.append(buildErrorMessage(rowIndex, OPTION_WRONG_NAME));
            valid = false;
        }

        Long positionId = null;
        if (isBlank(positionText)) {
            errors.append(buildErrorMessage(rowIndex, OPTION_WRONG_POSITION));
            valid = false;
        } else {
            positionId = positionMap.get(positionText.trim().toLowerCase(Locale.ROOT));
            if (positionId == null) {
                errors.append(buildErrorMessage(rowIndex, OPTION_WRONG_POSITION));
                valid = false;
            }
        }

        if (!valid) return;

        if (seenById.containsKey(employeeId)) {
            Employee existing = seenById.get(employeeId);
            existing.setFullName(fullName.trim());
            existing.setPositionId(positionId);
            rowIndexByEmployeeId.put(employeeId, rowIndex);
        } else {
            Employee employee = Employee.builder()
                    .id(employeeId)
                    .fullName(fullName.trim())
                    .employeeId(employeeId + "")
                    .positionId(positionId)
                    .build();
            validEmployees.add(employee);
            seenById.put(employeeId, employee);
            rowIndexByEmployeeId.put(employeeId, rowIndex);
        }
    }

    private void throwWrongFileTypeException() {
        throw new InvalidException(
                MessageConstants.EMPLOYEE.VALIDATION_IMPORT_WRONG_TYPE.code(),
                MessageConstants.EMPLOYEE.VALIDATION_IMPORT_WRONG_TYPE.messageCode());
    }

    private static boolean isBlank(String s) {
        return s == null || s.isBlank();
    }

    private static String buildErrorMessage(int rowNum, int option) {
        String errorDetail = "";
        if (option == OPTION_WRONG_ID)
            errorDetail = MessageUtils.getMessage(MessageConstants.EMPLOYEE.VALIDATION_ID_WRONG_FORMAT);
        else if (option == OPTION_WRONG_POSITION)
            errorDetail = MessageUtils.getMessage(MessageConstants.EMPLOYEE.VALIDATION_POSITION_NOT_FOUND);
        else
            errorDetail = MessageUtils.getMessage(MessageConstants.EMPLOYEE.VALIDATION_FULLNAME_REQUIRED);

        return MessageUtils.getMessage(CommonConstants.Text.ROW) + " " + (rowNum + 1) + ": " + errorDetail + "\n ";
    }

    private String getCellAsString(Cell cell, DataFormatter formatter) {
        if (cell == null) return null;
        String value = formatter.formatCellValue(cell);
        return value == null ? null : value.trim();
    }

    private Employee getIdOrThrow(Long Id) {
        return employeeMapper.findById(Id)
                .orElseThrow(() -> new InvalidException(
                        MessageConstants.EMPLOYEE.NOT_FOUND.code(),
                        MessageConstants.EMPLOYEE.NOT_FOUND.messageCode(),
                        new String[]{ String.valueOf(Id) }
                ));
    }

    private void checkPositionExistsOrThrow(Long positionId) {
        positionMapper.existsById(positionId)
                .orElseThrow(() -> new InvalidException(
                        MessageConstants.POSITION.POSITION_NOT_EXIST.code(),
                        MessageConstants.POSITION.POSITION_NOT_EXIST.messageCode()
                ));
    }

    private void checkTeamExistsOrThrow(Long teamId) {
        boolean isTeamExisted = teamMapper.findById(teamId).isPresent();
        if (!isTeamExisted) {
            throw new ResourceNotFoundException(
                    MessageConstants.TEAM.NOT_FOUND.code(),
                    MessageConstants.TEAM.NOT_FOUND.messageCode()
            );
        }
    }

    private void validateEmployeeDependencies(Long employeeId, String actionMessageKey) {
        List<String> linkedProjects = employeeProjectMapper.findProjectNamesByEmployeeId(employeeId);
        List<String> linkedTasks = taskMapper.findTaskCodesByEmployeeId(employeeId);

        if (!linkedProjects.isEmpty() || !linkedTasks.isEmpty()) {
            StringBuilder dependenciesDetail = new StringBuilder();

            if (!linkedProjects.isEmpty()) {
                // Get the "Project [{0}]" string from the properties file and pass the list
                String projectStr = String.join(", ", linkedProjects);
                dependenciesDetail.append(MessageUtils.getMessage(
                        MessageConstants.EMPLOYEE.DEPENDENCY_PROJECT,
                        new Object[]{projectStr}
                )).append(" ");
            }

            if (!linkedTasks.isEmpty()) {
                int displayLimit = 5;
                List<String> displayTasks = linkedTasks.size() > displayLimit ?
                        linkedTasks.subList(0, displayLimit) : linkedTasks;
                String taskStr = String.join(", ", displayTasks);

                if (linkedTasks.size() > displayLimit) {
                    // Get the "Task [{0}, and {1} other tasks]" string
                    int moreCount = linkedTasks.size() - displayLimit;
                    dependenciesDetail.append(MessageUtils.getMessage(
                            MessageConstants.EMPLOYEE.DEPENDENCY_TASK_MORE,
                            new Object[]{taskStr, moreCount}
                    ));
                } else {
                    // Get the "Task [{0}]" string
                    dependenciesDetail.append(MessageUtils.getMessage(
                            MessageConstants.EMPLOYEE.DEPENDENCY_TASK,
                            new Object[]{taskStr}
                    ));
                }
            }

            // Get the "Cannot delete..." or "Cannot update..." prefix message
            String actionPrefix = MessageUtils.getMessage(actionMessageKey);

            throw new InvalidException(
                    MessageConstants.EMPLOYEE.EMPLOYEE_DEPENDENCIES.code(),
                    MessageConstants.EMPLOYEE.EMPLOYEE_DEPENDENCIES.messageCode(),
                    new String[]{ actionPrefix, dependenciesDetail.toString().trim() }
            );
        }
    }
}

