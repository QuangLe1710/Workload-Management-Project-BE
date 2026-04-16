package com.cx.workload.controller.v1.impl;

import com.cx.workload.controller.base.MessageUtils;
import com.cx.workload.controller.base.ResponseHeader;
import com.cx.workload.controller.base.ResponseUtils;
import com.cx.workload.controller.v1.UserController;
import com.cx.workload.domain.request.GetAllUsersRequest;
import com.cx.workload.domain.request.UserCreateRequest;
import com.cx.workload.domain.request.UserResetPasswordRequest;
import com.cx.workload.domain.request.UserUpdateRequest;
import com.cx.workload.service.UserService;
import com.cx.workload.utils.constants.MessageConstants;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class UserControllerImpl implements UserController {

    private final UserService userService;
    private final ResponseHeader headers;

    @Override
    public ResponseEntity<?> createUser(UserCreateRequest request) {
        userService.createUser(request);
        String message = MessageUtils.getMessage(MessageConstants.USER.SUCCESS_CREATE);
        return ResponseUtils.ok(headers.getHeader(), message);
    }

    @Override
    public ResponseEntity<?> getUserById(Long id) {
        var user = userService.getUserById(id);
        String message = MessageUtils.getMessage(
                MessageConstants.USER.SUCCESS_GET,
                new Object[]{id}
        );
        return ResponseUtils.ok(headers.getHeader(), message, user);
    }

    @Override
    public ResponseEntity<?> getAllUsers(GetAllUsersRequest request) {
        return ResponseUtils.ok(headers.getHeader(), userService.getAllUsers(request));
    }

    @Override
    public ResponseEntity<?> getAllNonLeaderUsers() {
        String message = MessageUtils.getMessage(MessageConstants.USER.SUCCESS_GET_NON_LEADERS);
        return ResponseUtils.ok(headers.getHeader(), message, userService.getAllNonLeaderUsers());
    }

    @Override
    public ResponseEntity<?> updateUser(Long id, UserUpdateRequest request) {
        userService.updateUser(id, request);
        String message = MessageUtils.getMessage(
                MessageConstants.USER.SUCCESS_UPDATE,
                new Object[]{id}
        );
        return ResponseUtils.ok(headers.getHeader(), message);
    }

    @Override
    public ResponseEntity<?> deleteUser(Long id) {
        userService.deleteUser(id);
        String message = MessageUtils.getMessage(
                MessageConstants.USER.SUCCESS_DELETE,
                new Object[]{id}
        );
        return ResponseUtils.ok(headers.getHeader(), message);
    }

    @Override
    public ResponseEntity<?> resetPassword(Long id, UserResetPasswordRequest request) {
        userService.resetPassword(id, request);
        String message = MessageUtils.getMessage(
                MessageConstants.USER.SUCCESS_RESET_PASSWORD,
                new Object[]{id}
        );
        return ResponseUtils.ok(headers.getHeader(), message);
    }

}

