package com.cx.workload.domain.response;

import com.cx.workload.domain.dto.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GetDashboardResponse {

    private List<Widget> widgets = new ArrayList<>();

    private List<PointChart> pointCharts = new ArrayList<>();

    private List<TaskChart> taskCharts = new ArrayList<>();

    private List<DetailedMemberPerformance> detailedMemberPerformances = new ArrayList<>();

    private List<TeamPerformanceDto> teamPerformances = new ArrayList<>();

    private List<RecentTaskDto> recentTasks = new ArrayList<>();

    private List<WeeklyPerformanceDto> weeklyPerformances = new ArrayList<>();

}
