package com.cx.workload.mapper;

import com.cx.workload.entity.Position;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Optional;

@Mapper
public interface PositionMapper {

    Optional<Long> findIdByName(@Param("positionName") String positionName);

    Optional<String> findNameById(@Param("id") Long id);

    List<Position> findAll();

    Optional<Long> existsById(@Param("id") Long id);

    Optional<Position> findById(@Param("id") Long id);

    boolean existsByCode(@Param("code") String code, @Param("id") Long id);

    boolean existsByName(@Param("name") String name, @Param("id") Long id);

    Long insert(Position position);

    void update(@Param("position") Position position);
}


