package com.cx.workload.entity;

import lombok.*;
import org.apache.ibatis.type.Alias;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Alias("Team")
public class Team extends Audit {

    private Long id;

    private String code;

    private String name;

    private String description;

    private Long leaderId;

}
