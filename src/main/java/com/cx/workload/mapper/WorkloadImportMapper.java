package com.cx.workload.mapper;

import com.cx.workload.entity.Task;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDateTime;
import java.util.List;

@Mapper
public interface WorkloadImportMapper {

    void insertTasks(
            @Param("list") List<Task> tasks,
            @Param("cutoffDate") LocalDateTime cutoffDate
    );

}
