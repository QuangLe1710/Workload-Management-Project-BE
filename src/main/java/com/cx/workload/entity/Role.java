package com.cx.workload.entity;

import lombok.Getter;
import lombok.Setter;
import org.apache.ibatis.type.Alias;

@Getter
@Setter
@Alias("Role")
public class Role extends Audit {

    private Long id;

    private String code;

    private String name;

}
