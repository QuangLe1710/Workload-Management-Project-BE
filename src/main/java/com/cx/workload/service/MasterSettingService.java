package com.cx.workload.service;

import com.cx.workload.controller.base.PageResponse;
import com.cx.workload.domain.request.GetAllMasterSettingRequest;
import com.cx.workload.domain.request.MasterSettingCreateRequest;
import com.cx.workload.domain.request.MasterSettingUpdateRequest;
import com.cx.workload.entity.MasterSetting;

import java.util.List;

public interface MasterSettingService {

    void createMasterSetting(MasterSettingCreateRequest request);

    MasterSetting getMasterSettingById(Long id);

    // Deprecated: code is no longer unique, use getMasterSettingsByGroupCode instead
    // MasterSetting getMasterSettingByCode(String code);

    List<MasterSetting> getMasterSettingsByGroupCode(String groupCode, String code, String value);

    PageResponse<MasterSetting> getAllMasterSettings(GetAllMasterSettingRequest request);

    void updateMasterSetting(Long id, MasterSettingUpdateRequest request);

    void deleteMasterSetting(Long id);

}
