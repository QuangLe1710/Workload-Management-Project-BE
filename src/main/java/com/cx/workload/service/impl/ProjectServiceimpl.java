package com.cx.workload.service.impl;

import com.cx.workload.config.exception.InvalidException;
import com.cx.workload.config.exception.ResourceNotFoundException;
import com.cx.workload.controller.base.PageResponse;
import com.cx.workload.domain.dto.EmployeeProjectDto;
import com.cx.workload.domain.dto.ProjectDto;
import com.cx.workload.domain.request.*;
import com.cx.workload.domain.response.GetAllProjectResponse;
import com.cx.workload.entity.Employee;
import com.cx.workload.entity.Project;
import com.cx.workload.mapper.EmployeeMapper;
import com.cx.workload.mapper.EmployeeProjectMapper;
import com.cx.workload.mapper.ProjectMapper;
import com.cx.workload.mapper.TaskMapper;
import com.cx.workload.service.ProjectService;
import com.cx.workload.utils.PaginationUtils;
import com.cx.workload.utils.MaskIdUtils;
import com.cx.workload.utils.constants.MessageConstants;
import com.cx.workload.utils.validation.ValidationUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProjectServiceimpl implements ProjectService {
    private final ProjectMapper projectMapper;
    private final TaskMapper taskMapper;
    private final EmployeeProjectMapper employeeProjectMapper;
    private final EmployeeMapper employeeMapper;

    @Transactional
    @Override
    public void createProject(ProjectCreateRequest request) {
        if(projectMapper.existsByCode(request.getCode(), null))
            throw new InvalidException(MessageConstants.Project.CODE_IS_EXISTED);

        if(request.getKey() != null && projectMapper.existsByKey(request.getKey(), null))
            throw new InvalidException(MessageConstants.Project.KEY_IS_EXISTED);

        if(ValidationUtils.stringIsNullOrEmpty(request.getName()))
            throw new InvalidException(MessageConstants.Project.NAME_REQUIRED);

        Project project = new Project();
        project.setCode(request.getCode());
        project.setName(request.getName());
        project.setToken(request.getToken());
        project.setKey(request.getKey());
        project.setTeamId(request.getTeamId());

        project.preInsert();
        projectMapper.insert(project);
    }

    @Override
    public ProjectDto getProjectById(Long id) {
        ProjectDto project = projectMapper.findByIdWithEmployee(id)
                .orElseThrow(() -> new ResourceNotFoundException(MessageConstants.Project.NOT_FOUND));

        if (project.getEmployee() != null) {
            List<EmployeeProjectDto> maskedEmployees = project.getEmployee().stream()
                    .map(emp -> {
                        if (emp == null) return null;
                        if (emp.getEmployeeId() != null) {
                            emp.setEmployeeId(MaskIdUtils.maskEmployeeId(emp.getEmployeeId()));
                        }
                        return emp;
                    })
                    .collect(Collectors.toList());
            project.setEmployee(maskedEmployees);
        }

        return project;
    }

    @Override
    public PageResponse<GetAllProjectResponse> getAllProjects(GetAllProjectRequest request) {
        var totalElements = projectMapper.count(request);
        return new PageResponse<>(projectMapper.findAllWithTeam(request), totalElements, PaginationUtils.calculateTotalPages(totalElements, request.getSize()));
    }

    @Override
    @Transactional
    public void updateProject(Long id, ProjectUpdateRequest request) {
        var project = projectMapper.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(MessageConstants.Project.NOT_FOUND));

        if(ValidationUtils.stringIsNullOrEmpty(request.getName()))
            throw new InvalidException(MessageConstants.Project.NAME_REQUIRED);

        if (projectMapper.existsByCode(request.getCode(), id))
            throw new InvalidException(MessageConstants.Project.CODE_IS_EXISTED);

        if(request.getKey() != null && projectMapper.existsByKey(request.getKey(), id))
            throw new InvalidException(MessageConstants.Project.KEY_IS_EXISTED);

        project.setCode(request.getCode());
        project.setToken(request.getToken());
        project.setName(request.getName());
        project.setTeamId(request.getTeamId());
        project.setKey(request.getKey());
        project.preUpdate();
        projectMapper.update(project);

    }

    @Override
    @Transactional
    public void deleteProject(Long id) {
        var project = projectMapper.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(MessageConstants.Project.NOT_FOUND));

        if (taskMapper.countByProjectId(id) > 0)
            throw new InvalidException(MessageConstants.Project.HAS_LINKED_TASKS);

        project.softDelete();
        projectMapper.update(project);
        taskMapper.softDeleteByProjectId(id);
    }

    @Override
    @Transactional
    public void assignEmployees(Long id, AssignEmployeeOfProjectRequest request) {
        // validate project exists
        projectMapper.findById(id).orElseThrow(() -> new ResourceNotFoundException(MessageConstants.Project.NOT_FOUND));

        var filterEmployee = new GetAllEmployeeRequest();
        filterEmployee.setIsPaging(false);
        Set<Long> allEmployeeIdSet = new HashSet<>(employeeMapper.findAll(filterEmployee).stream()
                .map(Employee::getId)
                .toList());

        List<AssignedEmployeeRequest> upsertItems = new ArrayList<>();
        List<AssignedEmployeeRequest> updates = new ArrayList<>();

        for (AssignedEmployeeRequest item : request.getAssignedEmployees()) {
            if (item == null) continue;

            if (item.getEmployeeId() == null) {
                throw new InvalidException(400, MessageConstants.EMPLOYEE.VALIDATION_ID_REQUIRED);
            }

            if (!allEmployeeIdSet.contains(item.getEmployeeId()))
                throw new InvalidException(MessageConstants.EMPLOYEE.NOT_FOUND);

            if (item.getEmployeeProjectId() != null)
                updates.add(item);
            else
                upsertItems.add(item);
        }

        List<Long> dbIds = employeeProjectMapper.findIdsByProjectId(id);

        Set<Long> requestIds = updates.stream()
                .map(AssignedEmployeeRequest::getEmployeeProjectId)
                .collect(Collectors.toSet());

        List<Long> idsToDelete = dbIds.stream()
                .filter(dbId -> !requestIds.contains(dbId))
                .collect(Collectors.toList());

        if (!idsToDelete.isEmpty()) {
            employeeProjectMapper.deleteByIds(idsToDelete);
        }

        if (!upsertItems.isEmpty()) {
            employeeProjectMapper.upsertEmployeeProjectBatch(upsertItems, id);
        }

        for (AssignedEmployeeRequest upd : updates) {
            String workingScope = upd.getWorkingScopeStr();
            String status = upd.getEmployeeStatusStr();
            employeeProjectMapper.updateEmployeeProjectById(upd.getEmployeeProjectId(), upd.getProjectRole(), workingScope, status);
        }
    }
}
