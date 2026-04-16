package com.cx.workload.controller.v0.impl;

import com.cx.workload.controller.base.MessageUtils;
import com.cx.workload.controller.base.ResponseHeader;
import com.cx.workload.controller.base.ResponseUtils;
import com.cx.workload.controller.v0.TaskController;
import com.cx.workload.domain.request.GetAllTaskRequest;
import com.cx.workload.service.JiraTaskCrawlService;
import com.cx.workload.service.TaskService;
import com.cx.workload.utils.constants.MessageConstants;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class TaskControllerImpl implements TaskController {
    private final TaskService taskService;
    private final ResponseHeader headers;
    private final JiraTaskCrawlService crawlService;

    @Override
    public ResponseEntity<?> getAllTasks(GetAllTaskRequest request) {
        return ResponseUtils.ok(headers.getHeader(), taskService.getAllTasks(request));
    }

    @Override
    public ResponseEntity<?> crawJira() {
        crawlService.executeCrawling();
        String message = MessageUtils.getMessage(MessageConstants.Task.SUCCESS_CRAWL);
        return ResponseUtils.ok(new HttpHeaders(), message);
    }
}
