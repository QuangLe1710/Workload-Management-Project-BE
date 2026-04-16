package com.cx.workload.service.impl;

import com.cx.workload.config.exception.InvalidException;
import com.cx.workload.domain.dto.Activity;
import com.cx.workload.domain.dto.DetailedMemberPerformance;
import com.cx.workload.domain.dto.PointChart;
import com.cx.workload.domain.dto.Widget;
import com.cx.workload.domain.request.GetAllEmployeeRequest;
import com.cx.workload.domain.request.GetAllProjectRequest;
import com.cx.workload.domain.request.GetDashboardRequest;
import com.cx.workload.domain.response.GetDashboardResponse;
import com.cx.workload.mapper.EmployeeMapper;
import com.cx.workload.mapper.MasterSettingMapper;
import com.cx.workload.mapper.ProjectMapper;
import com.cx.workload.mapper.TaskMapper;
import com.cx.workload.service.DashboardService;
import com.cx.workload.utils.DatetimeUtils;
import com.cx.workload.utils.MaskIdUtils;
import com.cx.workload.utils.SecurityUtils;
import com.cx.workload.utils.constants.MasterSettingConstants;
import com.cx.workload.utils.constants.MessageConstants;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DashboardServiceImpl implements DashboardService {
    private final EmployeeMapper employeeMapper;
    private final TaskMapper taskMapper;
    private final ProjectMapper projectMapper;
    private final MasterSettingMapper masterSettingMapper;

    private final static String Label_EMPLOYEE = "Employees";
    private final static String Label_DEVELOPER = "Developer";
    private final static String Label_BRSE = "BrSE";
    private final static String Label_PROJECT = "Project";

    private final static String POSITION_CODE_DEV = "developer";
    private final static String POSITION_CODE_BR = "brse";

    @Override
    public GetDashboardResponse getDashboard(GetDashboardRequest request) {

        if (!SecurityUtils.isAdmin()) {
            Long myTeamId = SecurityUtils.getCurrentTeamId();
            request.setTeamId(myTeamId);
        }

        boolean isTimeRangeTooLarge = false;

        if (request.getStartTime() == null && request.getEndTime() == null) {
            // TRƯỜNG HỢP 1: Frontend không gửi gì cả -> Lấy kỳ chốt công mặc định của hệ thống
            var settings = masterSettingMapper.findByGroupCode(
                    MasterSettingConstants.GroupCode.SYSTEM_CONFIG,
                    MasterSettingConstants.Code.CUTOFF_DAY
            );

            if (settings != null && !settings.isEmpty()) {
                int cutoffDay = Integer.parseInt(settings.getFirst().getValue().trim());
                LocalDateTime now = LocalDateTime.now();

                LocalDateTime calculatedStartTime = DatetimeUtils.calculateCutoffDate(cutoffDay, now);
                LocalDateTime nextMonth = calculatedStartTime.plusMonths(1).withDayOfMonth(1);
                int validEndDay = Math.min(cutoffDay, nextMonth.toLocalDate().lengthOfMonth());
                LocalDateTime calculatedEndTime = nextMonth.withDayOfMonth(validEndDay)
                        .with(LocalTime.MIN)
                        .minusNanos(1);

                request.setStartTime(calculatedStartTime);
                request.setEndTime(calculatedEndTime);
            }
        }
        else if (request.getStartTime() == null && request.getEndTime() != null) {
            request.setStartTime(request.getEndTime().minusWeeks(4));
        }
        else if (request.getStartTime() != null && request.getEndTime() == null) {
            request.setEndTime(request.getStartTime().plusWeeks(4).minusNanos(1));
        }
        else {
            // ==========================================================
            // KHI FRONTEND GỬI ĐỦ CẢ 2 TRƯỜNG: VÀO KHU VỰC "KIỂM SOÁT"
            // ==========================================================

            // 1. Xử lý thời gian bị ngược (Swap)
            if (request.getStartTime().isAfter(request.getEndTime())) {
                LocalDateTime temp = request.getStartTime();
                request.setStartTime(request.getEndTime());
                request.setEndTime(temp);
            }

            // 2. Xử lý chọn cùng 1 ngày (Ép về 00:00:00 và 23:59:59)
            if (request.getStartTime().toLocalDate().isEqual(request.getEndTime().toLocalDate())) {
                request.setStartTime(request.getStartTime().with(LocalTime.MIN));
                request.setEndTime(request.getEndTime().with(LocalTime.MAX).minusNanos(1));
            }

            if (request.getStartTime().toLocalDate().plusMonths(1).isBefore(request.getEndTime().toLocalDate())) {
                isTimeRangeTooLarge = true;
            }
        }

        var response = new GetDashboardResponse();

        setWidget(response.getWidgets(), request);
        response.setPointCharts(employeeMapper.getPointChart(request));
        response.setTaskCharts(employeeMapper.getTaskChart(request));
        List<DetailedMemberPerformance> performances = employeeMapper.getDetailedMemberPerformances(request);
        performances.forEach(perf ->
                perf.setEmployeeId(MaskIdUtils.maskEmployeeId(perf.getEmployeeId()))
        );
        response.setDetailedMemberPerformances(performances);
        response.setTeamPerformances(employeeMapper.getTeamPerformances(request));
        response.setRecentTasks(taskMapper.getRecentCompletedTasks(request));

        if (isTimeRangeTooLarge) {
            response.setWeeklyPerformances(new ArrayList<>()); // Gửi mảng rỗng cho Frontend ẩn chart
        } else {
            response.setWeeklyPerformances(taskMapper.getWeeklyPerformances(request));
        }

        return response;
    }

    private void setWidget(List<Widget> widgets, GetDashboardRequest request) {
        var filterEmployee = new GetAllEmployeeRequest();
        filterEmployee.setIsPaging(false);

        if (request.getTeamId() != null) {
            filterEmployee.setTeamId(request.getTeamId());
        }

        if (request.getProjectId() != null ) {
            filterEmployee.setProjectId(request.getProjectId());
        }

        var employees = employeeMapper.findAll(filterEmployee);

        widgets.add(Widget.builder().id(1).label(Label_EMPLOYEE).number((long) employees.size()).build());

        widgets.add(Widget.builder().id(2).label(Label_DEVELOPER).number(employees.stream()
                .filter(e ->  e.getPosition() != null && POSITION_CODE_DEV.equals(e.getPosition().getCode()))
                .count()).build());

        widgets.add(Widget.builder().id(3).label(Label_BRSE).number(employees.stream()
                .filter(e -> e.getPosition() != null && POSITION_CODE_BR.equals(e.getPosition().getCode()))
                .count()).build());

        var filterProject = new GetAllProjectRequest();
        filterProject.setIsPaging(false);

        // 2. Phân quyền Widget Dự án: Chỉ đếm các dự án có liên quan đến Team này
        if (request.getTeamId() != null) {
            filterProject.setTeamIdByToken(request.getTeamId());
        }

        // THÊM ĐOẠN NÀY VÀO: Lọc đích danh Project nếu Frontend có gửi lên
        if (request.getProjectId() != null) {
            // Lưu ý: GetAllProjectRequest phải có field `id` (kiểu Long)
            filterProject.setProjectId(request.getProjectId());
        }

        widgets.add(Widget.builder().id(4).label(Label_PROJECT).number((long)projectMapper.count(filterProject)).build());
    }
}
