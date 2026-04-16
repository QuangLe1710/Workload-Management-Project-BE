package com.cx.workload.controller.v1.impl;

import com.cx.workload.controller.base.MessageUtils;
import com.cx.workload.controller.base.ResponseHeader;
import com.cx.workload.controller.base.ResponseUtils;
import com.cx.workload.controller.v1.RoleController;
import com.cx.workload.domain.request.RoleCreateRequest;
import com.cx.workload.domain.request.RoleUpdateRequest;
import com.cx.workload.service.RoleService;
import com.cx.workload.utils.constants.MessageConstants;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class RoleControllerImpl implements RoleController {

    private final RoleService roleService;
    private final ResponseHeader headers;

    @Override
    public ResponseEntity<?> getAllRoles() {
        String message = MessageUtils.getMessage(MessageConstants.ROLE.SUCCESS_GET_ALL);
        return ResponseUtils.ok(headers.getHeader(), message, roleService.getAllRoles());
    }

    @Override
    public ResponseEntity<?> getRoleById(Long id) {
        String message = MessageUtils.getMessage(
                MessageConstants.ROLE.SUCCESS_GET,
                new Object[]{id}
        );
        return ResponseUtils.ok(headers.getHeader(), message, roleService.getRoleById(id));
    }

    @Override
    public ResponseEntity<?> createRole(RoleCreateRequest request) {
        roleService.createRole(request);
        String message = MessageUtils.getMessage(MessageConstants.ROLE.SUCCESS_CREATE);
        return ResponseUtils.ok(new HttpHeaders(), message);
    }

    @Override
    public ResponseEntity<?> updateRole(Long id, RoleUpdateRequest request) {
        roleService.updateRole(id, request);
        String message = MessageUtils.getMessage(
                MessageConstants.ROLE.SUCCESS_UPDATE,
                new Object[]{id}
        );
        return ResponseUtils.ok(headers.getHeader(), message);
    }

    @Override
    public ResponseEntity<?> deleteRole(Long id) {
        roleService.deleteRole(id);
        String message = MessageUtils.getMessage(
                MessageConstants.ROLE.SUCCESS_DELETE,
                new Object[]{id}
        );
        return ResponseUtils.ok(headers.getHeader(), message);
    }
}
