package com.cx.workload.controller.v0;

import com.cx.workload.domain.request.AssignEmployeeOfProjectRequest;
import com.cx.workload.domain.request.GetAllProjectRequest;
import com.cx.workload.domain.request.ProjectCreateRequest;
import com.cx.workload.domain.request.ProjectUpdateRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/api/v0/projects")
public interface ProjectController {
    @PostMapping
    @PreAuthorize("hasRole('ADMIN') or hasRole('TEAM_LEADER')")
    ResponseEntity<?> createProject(@RequestBody ProjectCreateRequest request);

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('TEAM_LEADER')")
    ResponseEntity<?> getProject(@PathVariable Long id);

    @GetMapping
    @PreAuthorize("hasRole('ADMIN') or hasRole('TEAM_LEADER')")
    ResponseEntity<?> getAllProjects(GetAllProjectRequest request);

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('TEAM_LEADER')")
    ResponseEntity<?> updateProject(@PathVariable Long id, @RequestBody ProjectUpdateRequest request);

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('TEAM_LEADER')")
    ResponseEntity<?> deleteProject(@PathVariable Long id);

    @PostMapping("/{id}/employees")
    ResponseEntity<?> assignEmployees(@PathVariable Long id, @RequestBody AssignEmployeeOfProjectRequest request);
}
