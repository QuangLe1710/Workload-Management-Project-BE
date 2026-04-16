package com.cx.workload.service;

import com.cx.workload.controller.base.PageResponse;
import com.cx.workload.domain.request.GetAllUsersRequest;
import com.cx.workload.domain.request.UserCreateRequest;
import com.cx.workload.domain.request.UserResetPasswordRequest;
import com.cx.workload.domain.request.UserUpdateRequest;
import com.cx.workload.domain.response.UserResponse;

import java.util.List;

public interface UserService {

    void createUser(UserCreateRequest request);

    UserResponse getUserById(Long id);

    PageResponse<UserResponse> getAllUsers(GetAllUsersRequest request);

    List<UserResponse> getAllNonLeaderUsers();

    void updateUser(Long id, UserUpdateRequest request);

    void deleteUser(Long id);

    void resetPassword(Long id, UserResetPasswordRequest request);

}
