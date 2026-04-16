package com.cx.workload.controller.v1.impl;

import com.cx.workload.controller.base.MessageUtils;
import com.cx.workload.controller.base.ResponseHeader;
import com.cx.workload.controller.base.ResponseUtils;
import com.cx.workload.controller.v1.PositionController;
import com.cx.workload.domain.request.PositionCreateRequest;
import com.cx.workload.domain.request.PositionUpdateRequest;
import com.cx.workload.service.PositionService;
import com.cx.workload.utils.constants.MessageConstants;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class PositionControllerImpl implements PositionController {

    private final PositionService positionService;
    private final ResponseHeader headers;

    @Override
    public ResponseEntity<?> getAllPositions() {
        return ResponseUtils.ok(headers.getHeader(), positionService.getAllPositions());
    }

    @Override
    public ResponseEntity<?> createPosition(PositionCreateRequest request) {
        positionService.createPosition(request);
        String message = MessageUtils.getMessage(MessageConstants.POSITION.SUCCESS_CREATE);
        return ResponseUtils.ok(new HttpHeaders(), message);
    }

    @Override
    public ResponseEntity<?> updatePosition(Long id, PositionUpdateRequest request) {
        positionService.updatePosition(id, request);
        String message = MessageUtils.getMessage(MessageConstants.POSITION.SUCCESS_UPDATE);
        return ResponseUtils.ok(new HttpHeaders(), message);
    }

    @Override
    public ResponseEntity<?> deletePosition(Long id) {
        positionService.deletePosition(id);
        String message = MessageUtils.getMessage(MessageConstants.POSITION.SUCCESS_DELETE);
        return ResponseUtils.ok(new HttpHeaders(), message);
    }
}
