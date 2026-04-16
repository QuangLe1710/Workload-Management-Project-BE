package com.cx.workload.domain.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TeamResponse {

    private Long id;

    private String code;

    private String name;

    private String description;

    private Long leaderId;

    private String leaderUsername;

}
