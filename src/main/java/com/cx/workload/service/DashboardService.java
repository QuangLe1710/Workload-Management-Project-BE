package com.cx.workload.service;

import com.cx.workload.domain.request.GetDashboardRequest;
import com.cx.workload.domain.response.GetDashboardResponse;

public interface DashboardService {
    GetDashboardResponse getDashboard(GetDashboardRequest request);
}
