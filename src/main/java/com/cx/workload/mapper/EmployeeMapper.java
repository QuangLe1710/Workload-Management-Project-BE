package com.cx.workload.mapper;

import com.cx.workload.domain.dto.DetailedMemberPerformance;
import com.cx.workload.domain.dto.PointChart;
import com.cx.workload.domain.dto.TaskChart;
import com.cx.workload.domain.dto.TeamPerformanceDto;
import com.cx.workload.domain.request.GetAllEmployeeRequest;
import com.cx.workload.domain.request.GetDashboardRequest;
import com.cx.workload.domain.response.EmployeeDetailResponse;
import com.cx.workload.entity.Employee;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Mapper
public interface EmployeeMapper {

    List<Employee> findAll(GetAllEmployeeRequest getAllEmployeeRequest);

    int count(GetAllEmployeeRequest getAllEmployeeRequest);

    Optional<Employee> findById(@Param("Id") Long Id);

    EmployeeDetailResponse findByIdWorkload(
            @Param("id") Long id,
            @Param("startDate") LocalDateTime startDate,
            @Param("endDate") LocalDateTime endDate
    );

    Optional<Employee> findByEmployeeId(@Param("employeeId") String employeeId);

    int deleteById(@Param("Id") Long Id);

    void insertEmployee(Employee employee);

    void updateEmployee(
            @Param("Id") Long Id,
            @Param("fullName") String fullName,
            @Param("positionId") Long positionId,
            @Param("employeeId") String employeeId,
            @Param("teamId") Long teamId
    );

    void nullifyPositionByPositionId(@Param("positionId") Long positionId);

    void batchUpsertEmployees(@Param("employees") List<Employee> employees, @Param("teamId") Long teamId);

    List<PointChart> getPointChart(GetDashboardRequest request);

    List<TaskChart> getTaskChart(GetDashboardRequest request);

    List<DetailedMemberPerformance> getDetailedMemberPerformances(GetDashboardRequest request);

    List<TeamPerformanceDto> getTeamPerformances(GetDashboardRequest request);

    List<Employee> findByIds(@Param("ids") List<Long> ids);
}
