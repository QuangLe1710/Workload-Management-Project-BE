package com.cx.workload.mapper;

import com.cx.workload.entity.RefreshToken;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDateTime;
import java.util.Optional;

@Mapper
public interface RefreshTokenMapper {

    Optional<RefreshToken> findByToken(@Param("token") String token);

    Optional<RefreshToken> findByUserId(@Param("userId") Long userId);

    int insert(RefreshToken refreshToken);

    int update(RefreshToken refreshToken);

    int revokeToken(@Param("token") String token);

    int revokeAllByUserId(@Param("userId") Long userId);

    int deleteExpiredTokens(@Param("expiresAt") LocalDateTime expiresAt);

    boolean isValid(@Param("token") String token);

}
