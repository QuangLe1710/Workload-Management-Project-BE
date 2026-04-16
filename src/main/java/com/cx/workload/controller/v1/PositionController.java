package com.cx.workload.controller.v1;

import com.cx.workload.domain.request.PositionCreateRequest;
import com.cx.workload.domain.request.PositionUpdateRequest;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/api/v1/positions")
public interface PositionController {

    @GetMapping
    ResponseEntity<?> getAllPositions();

    @PostMapping
    ResponseEntity<?> createPosition(@Valid @RequestBody PositionCreateRequest request);

    @PutMapping("/{id}")
    ResponseEntity<?> updatePosition(@PathVariable Long id, @Valid @RequestBody PositionUpdateRequest request);

    @DeleteMapping("/{id}")
    ResponseEntity<?> deletePosition(@PathVariable Long id);
}
