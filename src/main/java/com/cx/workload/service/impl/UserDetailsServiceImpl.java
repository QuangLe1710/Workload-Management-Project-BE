package com.cx.workload.service.impl;

import com.cx.workload.config.exception.InvalidException;
import com.cx.workload.config.exception.ResourceNotFoundException;
import com.cx.workload.config.security.service.UserDetailsImpl;
import com.cx.workload.controller.base.PageResponse;
import com.cx.workload.domain.request.GetAllUsersRequest;
import com.cx.workload.domain.request.UserCreateRequest;
import com.cx.workload.domain.request.UserResetPasswordRequest;
import com.cx.workload.domain.request.UserUpdateRequest;
import com.cx.workload.domain.response.UserResponse;
import com.cx.workload.entity.Team;
import com.cx.workload.entity.User;
import com.cx.workload.mapper.TeamMapper;
import com.cx.workload.mapper.UserMapper;
import com.cx.workload.mapper.RoleMapper;
import com.cx.workload.service.UserService;
import com.cx.workload.utils.PaginationUtils;
import com.cx.workload.utils.constants.MessageConstants;
import com.cx.workload.utils.enumm.RoleType;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Primary;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Primary
@RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService, UserService {

    private final UserMapper userMapper;
    private final TeamMapper teamMapper;
    private final RoleMapper roleMapper;
    private final PasswordEncoder passwordEncoder;

    // ==================== UserDetailsService ====================

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userMapper.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException(
                        MessageConstants.AUTHENTICATION.BAD_CREDENTIAL.messageCode()
                ));
        return UserDetailsImpl.build(user);
    }

    // ==================== UserService ====================

    @Transactional
    @Override
    public void createUser(UserCreateRequest request) {
        if (userMapper.existsByUsername(request.getUsername())) {
            throw new InvalidException(MessageConstants.USER.USERNAME_EXISTS);
        }

        validateRoleExists(request.getRoleId());

        if (request.getTeamId() != null) {
            validateTeamExists(request.getTeamId());
        }

        User user = new User();
        user.setUsername(request.getUsername());
        user.setFullName(request.getFullName());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRoleId(request.getRoleId());
        user.setTeamId(request.getTeamId());
        user.setIsActive(true);
        user.preInsert();

        userMapper.insert(user);

        // Gán làm leader của team nếu có leadingTeamId
        if (request.getLeadingTeamId() != null) {
            assignLeaderToTeam(user.getId(), request.getLeadingTeamId());
        }
    }

    @Override
    public UserResponse getUserById(Long id) {
        User user = getUserByIdOrThrow(id);

        var leadingTeam = teamMapper.findLeadingTeamByUserId(id);

        UserResponse response = new UserResponse();
        response.setId(user.getId());
        response.setUsername(user.getUsername());
        response.setFullName(user.getFullName());
        response.setIsActive(user.getIsActive());
        response.setRoleId(user.getRoleId());
        if (user.getRole() != null) {
            response.setRoleCode(user.getRole().getCode());
            response.setRoleName(user.getRole().getName());
        }
        response.setTeamId(user.getTeamId());
        if (user.getTeam() != null) {
            response.setTeamCode(user.getTeam().getCode());
            response.setTeamName(user.getTeam().getName());
        }
        response.setIsTeamLeader(leadingTeam.isPresent());
        leadingTeam.ifPresent(t -> response.setLeadingTeamName(t.getName()));

        return response;
    }

    @Override
    public PageResponse<UserResponse> getAllUsers(GetAllUsersRequest request) {
        int totalElements = userMapper.count(request);
        return new PageResponse<>(
                userMapper.findAll(request),
                totalElements,
                PaginationUtils.calculateTotalPages(totalElements, request.getSize())
        );
    }

    @Override
    public List<UserResponse> getAllNonLeaderUsers() {
        return userMapper.findAllNonLeaders();
    }

    @Transactional
    @Override
    public void updateUser(Long id, UserUpdateRequest request) {
        getUserByIdOrThrow(id);

        validateRoleExists(request.getRoleId());

        if (request.getTeamId() != null) {
            validateTeamExists(request.getTeamId());
        }
        User user = new User();
        user.setId(id);
        user.setFullName(request.getFullName());
        user.setRoleId(request.getRoleId());
        user.setTeamId(request.getTeamId());
        user.setIsActive(request.getIsActive() != null ? request.getIsActive() : true);
        user.preUpdate();

        userMapper.update(user);

        // Tìm team user đang lead hiện tại (1 lần query duy nhất)
        var currentLeadingTeam = teamMapper.findLeadingTeamByUserId(id);
        Long currentLeadingTeamId = currentLeadingTeam.map(Team::getId).orElse(null);
        Long newLeadingTeamId = request.getLeadingTeamId();

        // Nếu role mới không phải TEAM_LEADER mà user đang lead 1 team → tự động xóa leader
        User updatedUser = getUserByIdOrThrow(id);
        boolean isNewRoleTeamLeader = updatedUser.getRole() != null
                && RoleType.TEAM_LEADER.getCode().equals(updatedUser.getRole().getCode());

        if (!isNewRoleTeamLeader && currentLeadingTeamId != null) {
            // Role không còn là TEAM_LEADER → hủy gán leader khỏi team hiện tại
            teamMapper.updateLeader(currentLeadingTeamId, null);
        } else if (newLeadingTeamId != null && !newLeadingTeamId.equals(currentLeadingTeamId)) {
            // Gán sang team mới — nếu đang lead team khác sẽ bị chặn bởi assignLeaderToTeam
            assignLeaderToTeam(id, newLeadingTeamId);
        } else if (newLeadingTeamId == null && currentLeadingTeamId != null) {
            // Truyền null → hủy gán leader khỏi team hiện tại
            teamMapper.updateLeader(currentLeadingTeamId, null);
        }
        // newLeadingTeamId == currentLeadingTeamId → không thay đổi gì
    }

    @Transactional
    @Override
    public void deleteUser(Long id) {
        getUserByIdOrThrow(id);

        // Không cho xóa nếu user đang là team leader
        teamMapper.findLeadingTeamByUserId(id).ifPresent(team -> {
            throw new InvalidException(
                    MessageConstants.TEAM.LEADER_ALREADY_LEADS.code(),
                    MessageConstants.TEAM.LEADER_ALREADY_LEADS.messageCode(),
                    new String[]{id.toString(), team.getName()}
            );
        });

        userMapper.deleteById(id);
    }

    @Transactional
    @Override
    public void resetPassword(Long id, UserResetPasswordRequest request) {
        User user = getUserByIdOrThrow(id);
        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
        user.preUpdate();
        userMapper.updatePassword(user);
    }

    // ==================== Helpers ====================

    private User getUserByIdOrThrow(Long id) {
        return userMapper.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        MessageConstants.USER.NOT_FOUND.code(),
                        MessageConstants.USER.NOT_FOUND.messageCode(),
                        new String[]{String.valueOf(id)}
                ));
    }

    private void validateTeamExists(Long teamId) {
        teamMapper.findById(teamId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        MessageConstants.TEAM.NOT_FOUND.code(),
                        MessageConstants.TEAM.NOT_FOUND.messageCode(),
                        new String[]{teamId.toString()}
                ));
    }

    private void validateRoleExists(Long roleId) {
        if (!roleMapper.existsById(roleId)) {
            throw new ResourceNotFoundException(
                    MessageConstants.USER.ROLE_NOT_FOUND.code(),
                    MessageConstants.USER.ROLE_NOT_FOUND.messageCode(),
                    new String[]{String.valueOf(roleId)}
            );
        }
    }

    /**
     * Gán user làm leader của team khi tạo/sửa user.
     * - User phải có role TEAM_LEADER.
     * - Nếu user đã là leader của team KHÁC → báo lỗi.
     * - Nếu team đã có leader khác → thay thế (leader cũ tự mất vị trí).
     */
    private void assignLeaderToTeam(Long userId, Long targetTeamId) {
        User user = getUserByIdOrThrow(userId);

        // 1. Phải có role TEAM_LEADER
        if (user.getRole() == null || !RoleType.TEAM_LEADER.getCode().equals(user.getRole().getCode())) {
            throw new InvalidException(
                    MessageConstants.USER.LEADER_ROLE_REQUIRED.code(),
                    MessageConstants.USER.LEADER_ROLE_REQUIRED.messageCode(),
                    new String[]{user.getUsername()}
            );
        }

        // 2. User không được đang lead một team KHÁC
        teamMapper.findLeadingTeamByUserId(userId).ifPresent(existingTeam -> {
            if (!existingTeam.getId().equals(targetTeamId)) {
                throw new InvalidException(
                        MessageConstants.USER.ALREADY_LEADS_TEAM.code(),
                        MessageConstants.USER.ALREADY_LEADS_TEAM.messageCode(),
                        new String[]{user.getUsername(), existingTeam.getName()}
                );
            }
        });

        // 3. Validate team tồn tại
        validateTeamExists(targetTeamId);

        // 4. Gán leader (nếu team đã có leader khác, sẽ tự bị thay thế)
        teamMapper.updateLeader(targetTeamId, userId);
    }
}