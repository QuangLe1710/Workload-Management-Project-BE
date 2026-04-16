package com.cx.workload.controller.v0;

import com.cx.workload.domain.request.GetAllProjectRequest;
import com.cx.workload.domain.request.GetAllTaskRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/api/v0/tasks")
public interface TaskController {
    @GetMapping
    ResponseEntity<?> getAllTasks(GetAllTaskRequest request);

    @GetMapping("/crawlJira")
    ResponseEntity<?> crawJira();
}
