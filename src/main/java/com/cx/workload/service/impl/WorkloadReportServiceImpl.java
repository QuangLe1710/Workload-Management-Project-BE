package com.cx.workload.service.impl;

import com.cx.workload.domain.dto.WorkloadReportItemDTO;
import com.cx.workload.domain.request.WorkloadReportRequest;
import com.cx.workload.domain.response.WorkloadReportResponse;
import com.cx.workload.domain.response.WorkloadReportResponse.EmployeeWorkloadDetail;
import com.cx.workload.domain.response.WorkloadReportResponse.PositionWorkloadDetail;
import com.cx.workload.domain.response.WorkloadReportResponse.ProjectWorkloadDetail;
import com.cx.workload.entity.MasterSetting;
import com.cx.workload.mapper.MasterSettingMapper;
import com.cx.workload.mapper.WorkloadReportMapper;
import com.cx.workload.service.WorkloadReportService;
import com.cx.workload.utils.MaskIdUtils;
import com.cx.workload.utils.SecurityUtils;
import com.cx.workload.utils.WorkloadReportExcelExporter;
import com.cx.workload.utils.constants.MasterSettingConstants;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class WorkloadReportServiceImpl implements WorkloadReportService {

    private final WorkloadReportMapper workloadReportMapper;
    private final MasterSettingMapper masterSettingMapper;

    @Override
    public List<WorkloadReportResponse> getWorkloadReport(WorkloadReportRequest request) {
        // Nếu không phải Admin thì chỉ lấy dữ liệu của team hiện tại
        if (!SecurityUtils.isAdmin()) {
            request.setTeamId(SecurityUtils.getCurrentTeamId());
        }

        List<WorkloadReportItemDTO> items = workloadReportMapper.getWorkloadReport(request);

        // Load color config 1 lần duy nhất trước vòng lặp
        List<MasterSetting> colorSettings = masterSettingMapper.findByGroupCode(
                MasterSettingConstants.GroupCode.UI_COLOR_CONFIG, null);

        // Dùng nested Map để lookup O(1) thay vì stream().filter() O(n)
        // teamId -> team
        Map<Long, WorkloadReportResponse> teamMap = new LinkedHashMap<>();
        // teamId_projectId -> project
        Map<String, ProjectWorkloadDetail> projectMap = new LinkedHashMap<>();
        // teamId_projectId_positionId -> position
        Map<String, PositionWorkloadDetail> positionMap = new LinkedHashMap<>();

        for (WorkloadReportItemDTO item : items) {
            // Get or create team – O(1)
            WorkloadReportResponse team = teamMap.computeIfAbsent(
                item.getTeamId(),
                k -> WorkloadReportResponse.builder()
                    .teamCode(item.getTeamCode())
                    .teamName(item.getTeamName())
                    .projects(new ArrayList<>())
                    .build()
            );

            // Get or create project – O(1)
            String projectKey = item.getTeamId() + "_" + item.getProjectId();
            ProjectWorkloadDetail project = projectMap.computeIfAbsent(
                projectKey,
                k -> {
                    ProjectWorkloadDetail newProject = ProjectWorkloadDetail.builder()
                        .projectId(item.getProjectId())
                        .projectCode(item.getProjectCode())
                        .projectName(item.getProjectName())
                        .projectTeam(item.getProjectTeam())
                        .positions(new ArrayList<>())
                        .build();
                    team.getProjects().add(newProject);
                    return newProject;
                }
            );

            // Get or create position – O(1)
            String positionKey = projectKey + "_" + item.getPositionId();
            PositionWorkloadDetail position = positionMap.computeIfAbsent(
                positionKey,
                k -> {
                    PositionWorkloadDetail newPosition = PositionWorkloadDetail.builder()
                        .positionId(item.getPositionId())
                        .positionCode(item.getPositionCode())
                        .positionName(item.getPositionName())
                        .employees(new ArrayList<>())
                        .build();
                    project.getPositions().add(newPosition);
                    return newPosition;
                }
            );

            // Add employee to position
            long performanceScore = item.getC1() + item.getC2() * 2 + item.getC3() * 3 + item.getC4() * 4 + item.getC5() * 5;
            String performanceScoreColor = resolveColor(performanceScore, colorSettings);

            EmployeeWorkloadDetail employee = EmployeeWorkloadDetail.builder()
                .employeeName(item.getEmployeeName())
                .employeeId(MaskIdUtils.maskEmployeeId(item.getEmployeeId()))
                .rawEmployeeId(item.getEmployeeId())
                .employeeStatus(item.getEmployeeStatus())
                .projectRole(item.getProjectRole())
                .workingScope(item.getWorkingScope())
                .status(item.getStatus())
                .c1(item.getC1())
                .c2(item.getC2())
                .c3(item.getC3())
                .c4(item.getC4())
                .c5(item.getC5())
                .performanceScore(performanceScore)
                .performanceScoreColor(performanceScoreColor)
                .build();
            position.getEmployees().add(employee);
        }

        return new ArrayList<>(teamMap.values());
    }

    /**
     * Resolve màu theo performanceScore dựa vào config UI_COLOR_CONFIG.
     * description có dạng "min-max" (vd: "1-19", "20-49", "20-100").
     * Trả null nếu không khớp range nào.
     */
    private String resolveColor(long performanceScore, List<MasterSetting> colorSettings) {
        for (MasterSetting setting : colorSettings) {
            String description = setting.getDescription();
            if (description == null || !description.contains("-")) {
                continue;
            }
            try {
                String[] parts = description.split("-", 2);
                long min = Long.parseLong(parts[0].trim());
                long max = Long.parseLong(parts[1].trim());
                if (performanceScore >= min && performanceScore <= max) {
                    return setting.getValue();
                }
            } catch (NumberFormatException ignored) {
                // skip setting có description không đúng format
            }
        }
        return null;
    }

    @Override
    public byte[] exportWorkloadReport(WorkloadReportRequest request) throws IOException {
        List<WorkloadReportResponse> reportData = getWorkloadReport(request);
        return WorkloadReportExcelExporter.export(reportData);
    }

}
