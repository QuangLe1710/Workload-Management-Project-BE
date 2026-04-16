package com.cx.workload.service;

import com.cx.workload.domain.request.RoleCreateRequest;
import com.cx.workload.domain.request.RoleUpdateRequest;
import com.cx.workload.entity.Role;

import java.util.List;

public interface RoleService {

    List<Role> getAllRoles();

    Role getRoleById(Long id);

    void createRole(RoleCreateRequest request);

    void updateRole(Long id, RoleUpdateRequest request);

    void deleteRole(Long id);

}
