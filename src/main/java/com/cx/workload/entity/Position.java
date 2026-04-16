package com.cx.workload.entity;

import lombok.Getter;
import lombok.Setter;
import org.apache.ibatis.type.Alias;

@Getter
@Setter
@Alias("Position")
public class Position extends Audit {

    private Long id;

    private String code;

    private String name;

}
