package com.cx.workload.mapper;

import com.cx.workload.domain.dto.RecentTaskDto;
import com.cx.workload.domain.dto.TaskDto;
import com.cx.workload.domain.dto.WeeklyPerformanceDto;
import com.cx.workload.domain.request.GetAllTaskRequest;
import com.cx.workload.domain.request.GetDashboardRequest;
import com.cx.workload.entity.Task;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Optional;

@Mapper
public interface TaskMapper {
    int count(GetAllTaskRequest request);

    List<TaskDto> findAll(GetAllTaskRequest request);

    int insert(Task task);

    Optional<Task> findByProjectIdAndCode(@Param("projectId") Long projectId, @Param("code") String code);

    int update(Task task);

    int softDeleteByProjectId(@Param("projectId") Long projectId);

    int countByProjectId(@Param("projectId") Long projectId);

    List<Task> findAllDefault();

    List<String> findTaskCodesByEmployeeId(@Param("employeeId") Long employeeId);

    List<RecentTaskDto> getRecentCompletedTasks(GetDashboardRequest request);

    List<WeeklyPerformanceDto> getWeeklyPerformances(GetDashboardRequest request);
}
