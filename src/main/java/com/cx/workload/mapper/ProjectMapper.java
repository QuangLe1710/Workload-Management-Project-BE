package com.cx.workload.mapper;

import com.cx.workload.domain.dto.ProjectDto;
import com.cx.workload.domain.request.GetAllProjectRequest;
import com.cx.workload.domain.response.GetAllProjectResponse;
import com.cx.workload.entity.Project;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Optional;

@Mapper
public interface ProjectMapper {
    Optional<Project> findById(@Param("id") Long id);

    boolean existsByCode(@Param("code") String code, @Param("id") Long id);

    boolean existsByKey(@Param("key") String key, @Param("id") Long id);

    Long insert(Project project);

    void update(@Param("project") Project project);

    List<Project> findAll(GetAllProjectRequest request);

    List<ProjectDto> findAllWithEmployee();

    Optional<ProjectDto> findByIdWithEmployee(@Param("id") Long id);

    int count(GetAllProjectRequest request);

    Optional<Long> findIdByName(@Param("name") String name);

    Optional<Project> findByCode(@Param("code") String code);

    Long insertAndGetId(Project project);

    List<GetAllProjectResponse> findAllWithTeam(GetAllProjectRequest request);

}
