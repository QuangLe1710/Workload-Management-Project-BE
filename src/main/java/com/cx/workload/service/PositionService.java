package com.cx.workload.service;

import com.cx.workload.domain.request.PositionCreateRequest;
import com.cx.workload.domain.request.PositionUpdateRequest;
import com.cx.workload.entity.Position;

import java.util.List;

public interface PositionService {

    List<Position> getAllPositions();

    void createPosition(PositionCreateRequest request);

    void updatePosition(Long id, PositionUpdateRequest request);

    void deletePosition(Long id);
}
