package com.cx.workload.mapper;

import com.cx.workload.domain.request.GetAllUsersRequest;
import com.cx.workload.domain.response.UserResponse;
import com.cx.workload.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Optional;

@Mapper
public interface UserMapper {

    Optional<User> findByUsername(@Param("username") String username);

    Optional<User> findById(@Param("id") Long id);

    boolean existsByUsername(@Param("username") String username);

    List<UserResponse> findAll(GetAllUsersRequest request);

    List<UserResponse> findAllNonLeaders();

    int count(GetAllUsersRequest request);

    int insert(User user);

    int update(@Param("user") User user);

    int updatePassword(User user);

    void deleteById(@Param("id") Long id);
}
