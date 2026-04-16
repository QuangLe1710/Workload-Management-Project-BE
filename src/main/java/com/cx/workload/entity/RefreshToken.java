package com.cx.workload.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.apache.ibatis.type.Alias;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Alias("RefreshToken")
public class RefreshToken  extends Audit {

    private Long id;

    private Long userId;

    private String token;

    private Boolean revoked = false;

    private LocalDateTime expiryDate;

}
