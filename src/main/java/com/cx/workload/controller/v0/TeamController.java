package com.cx.workload.controller.v0;

import com.cx.workload.domain.request.GetAllTeamRequest;
import com.cx.workload.domain.request.TeamCreateRequest;
import com.cx.workload.domain.request.TeamUpdateRequest;
import jakarta.validation.Valid;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/api/v0/teams")
public interface TeamController {

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    ResponseEntity<?> createTeam(@Valid @RequestBody TeamCreateRequest request);

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    ResponseEntity<?> getTeamById(@PathVariable Long id);

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    ResponseEntity<?> getAllTeams(@ParameterObject GetAllTeamRequest request);

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    ResponseEntity<?> updateTeam(@PathVariable Long id, @Valid @RequestBody TeamUpdateRequest request);

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    ResponseEntity<?> deleteTeam(@PathVariable Long id);

}
