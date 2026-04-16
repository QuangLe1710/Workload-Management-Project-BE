package com.cx.workload.entity;

import lombok.Getter;
import lombok.Setter;
import org.apache.ibatis.type.Alias;

@Getter
@Setter
@Alias("MasterSetting")
public class MasterSetting extends Audit {

    private Long id;

    private String groupCode;

    private String code;

    private String value;

    private String description;

}
