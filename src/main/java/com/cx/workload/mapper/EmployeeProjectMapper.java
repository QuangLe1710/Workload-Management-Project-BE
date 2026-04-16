package com.cx.workload.mapper;

import com.cx.workload.domain.request.AssignedEmployeeRequest;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface EmployeeProjectMapper {

    void insertEmployeeProject(@Param("employeeId") Long employeeId, @Param("projectId") Long projectId);

    int countByEmployeeAndProject(@Param("employeeId") Long employeeId, @Param("projectId") Long projectId);

    boolean existsByEmployeeIdAndProjectId(@Param("employeeId") Long employeeId, @Param("projectId") Long projectId);

    List<String> findProjectNamesByEmployeeId(@Param("employeeId") Long employeeId);

    void upsertEmployeeProjectBatch(@Param("items") List<AssignedEmployeeRequest> items, @Param("projectId") Long projectId);

    void updateEmployeeProjectById(@Param("id") Long id,
                                   @Param("projectRole") String projectRole,
                                   @Param("workingScope") String workingScope,
                                   @Param("status") String status);

    List<Long> findIdsByProjectId(@Param("projectId") Long projectId);

    void deleteByIds(@Param("ids") List<Long> ids);
}
