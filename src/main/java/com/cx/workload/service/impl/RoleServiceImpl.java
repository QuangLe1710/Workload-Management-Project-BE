package com.cx.workload.service.impl;

import com.cx.workload.config.exception.InvalidException;
import com.cx.workload.config.exception.ResourceNotFoundException;
import com.cx.workload.domain.request.RoleCreateRequest;
import com.cx.workload.domain.request.RoleUpdateRequest;
import com.cx.workload.entity.Role;
import com.cx.workload.mapper.RoleMapper;
import com.cx.workload.service.RoleService;
import com.cx.workload.utils.constants.MessageConstants;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RoleServiceImpl implements RoleService {

    private final RoleMapper roleMapper;

    @Override
    public List<Role> getAllRoles() {
        return roleMapper.findAll();
    }

    @Override
    public Role getRoleById(Long id) {
        return getRoleByIdOrThrow(id);
    }

    @Transactional
    @Override
    public void createRole(RoleCreateRequest request) {
        if (roleMapper.existsByCode(request.getCode(), null)) {
            throw new InvalidException(MessageConstants.ROLE.CODE_EXISTS);
        }
        if (roleMapper.existsByName(request.getName(), null)) {
            throw new InvalidException(MessageConstants.ROLE.NAME_EXISTS);
        }

        Role role = new Role();
        role.setCode(request.getCode().toUpperCase());
        role.setName(request.getName());
        role.preInsert();
        roleMapper.insert(role);
    }

    @Transactional
    @Override
    public void updateRole(Long id, RoleUpdateRequest request) {
        getRoleByIdOrThrow(id);

        if (roleMapper.existsByCode(request.getCode(), id)) {
            throw new InvalidException(MessageConstants.ROLE.CODE_EXISTS);
        }
        if (roleMapper.existsByName(request.getName(), id)) {
            throw new InvalidException(MessageConstants.ROLE.NAME_EXISTS);
        }

        Role role = new Role();
        role.setId(id);
        role.setCode(request.getCode().toUpperCase());
        role.setName(request.getName());
        role.preUpdate();
        roleMapper.update(role);
    }

    @Transactional
    @Override
    public void deleteRole(Long id) {
        Role role = getRoleByIdOrThrow(id);

        int linkedUsers = roleMapper.countUsersByRoleId(id);
        if (linkedUsers > 0) {
            throw new InvalidException(
                    MessageConstants.ROLE.HAS_LINKED_DATA.code(),
                    MessageConstants.ROLE.HAS_LINKED_DATA.messageCode(),
                    new String[]{String.valueOf(id), String.valueOf(linkedUsers)}
            );
        }

        role.softDelete();
        roleMapper.update(role);
    }

    // ==================== Helpers ====================

    private Role getRoleByIdOrThrow(Long id) {
        return roleMapper.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        MessageConstants.ROLE.NOT_FOUND.code(),
                        MessageConstants.ROLE.NOT_FOUND.messageCode(),
                        new String[]{String.valueOf(id)}
                ));
    }
}
