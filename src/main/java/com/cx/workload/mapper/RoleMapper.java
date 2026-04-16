package com.cx.workload.mapper;

import com.cx.workload.entity.Role;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Optional;

@Mapper
public interface RoleMapper {

    List<Role> findAll();

    Optional<Role> findById(@Param("id") Long id);

    boolean existsByCode(@Param("code") String code, @Param("id") Long id);

    boolean existsByName(@Param("name") String name, @Param("id") Long id);

    boolean existsById(@Param("id") Long id);

    int countUsersByRoleId(@Param("roleId") Long roleId);

    int insert(Role role);

    void update(@Param("role") Role role);
}
