package com.cx.workload.controller.v0.impl;

import com.cx.workload.controller.base.MessageUtils;
import com.cx.workload.controller.base.ResponseHeader;
import com.cx.workload.controller.base.ResponseUtils;
import com.cx.workload.controller.v0.MasterSettingController;
import com.cx.workload.domain.request.GetAllMasterSettingRequest;
import com.cx.workload.domain.request.MasterSettingCreateRequest;
import com.cx.workload.domain.request.MasterSettingUpdateRequest;
import com.cx.workload.service.MasterSettingService;
import com.cx.workload.utils.constants.MessageConstants;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class MasterSettingControllerImpl implements MasterSettingController {

    private final MasterSettingService masterSettingService;
    private final ResponseHeader headers;

    @Override
    public ResponseEntity<?> createMasterSetting(MasterSettingCreateRequest request) {
        masterSettingService.createMasterSetting(request);
        String message = MessageUtils.getMessage(MessageConstants.MASTER_SETTING.SUCCESS_CREATE);
        return ResponseUtils.ok(headers.getHeader(), message);
    }

    @Override
    public ResponseEntity<?> getMasterSettingById(Long id) {
        var masterSetting = masterSettingService.getMasterSettingById(id);
        String message = MessageUtils.getMessage(
                MessageConstants.MASTER_SETTING.SUCCESS_GET,
                new Object[]{id}
        );
        return ResponseUtils.ok(headers.getHeader(), message, masterSetting);
    }

    // Deprecated: code is no longer unique, use getMasterSettingsByGroupCode instead
    // @Override
    // public ResponseEntity<?> getMasterSettingByCode(String code) {
    //     var masterSetting = masterSettingService.getMasterSettingByCode(code);
    //     String message = MessageUtils.getMessage(
    //             MessageConstants.MASTER_SETTING.SUCCESS_GET,
    //             new Object[]{code}
    //     );
    //     return ResponseUtils.ok(headers.getHeader(), message, masterSetting);
    // }

    @Override
    public ResponseEntity<?> getMasterSettingsByGroupCode(String groupCode, String code, String value) {
        var masterSettings = masterSettingService.getMasterSettingsByGroupCode(groupCode, code, value);
        String message = MessageUtils.getMessage(
                MessageConstants.MASTER_SETTING.SUCCESS_GET_BY_GROUP_CODE,
                new Object[]{groupCode}
        );
        return ResponseUtils.ok(headers.getHeader(), message, masterSettings);
    }

    @Override
    public ResponseEntity<?> getAllMasterSettings(GetAllMasterSettingRequest request) {
        return ResponseUtils.ok(headers.getHeader(), masterSettingService.getAllMasterSettings(request));
    }

    @Override
    public ResponseEntity<?> updateMasterSetting(Long id, MasterSettingUpdateRequest request) {
        masterSettingService.updateMasterSetting(id, request);
        String message = MessageUtils.getMessage(
                MessageConstants.MASTER_SETTING.SUCCESS_UPDATE,
                new Object[]{id}
        );
        return ResponseUtils.ok(headers.getHeader(), message);
    }

    @Override
    public ResponseEntity<?> deleteMasterSetting(Long id) {
        masterSettingService.deleteMasterSetting(id);
        String message = MessageUtils.getMessage(
                MessageConstants.MASTER_SETTING.SUCCESS_DELETE,
                new Object[]{id}
        );
        return ResponseUtils.ok(headers.getHeader(), message);
    }

}
