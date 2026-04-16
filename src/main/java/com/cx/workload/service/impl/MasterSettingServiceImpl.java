package com.cx.workload.service.impl;

import com.cx.workload.config.exception.InvalidException;
import com.cx.workload.config.exception.ResourceNotFoundException;
import com.cx.workload.controller.base.PageResponse;
import com.cx.workload.domain.request.GetAllMasterSettingRequest;
import com.cx.workload.domain.request.MasterSettingCreateRequest;
import com.cx.workload.domain.request.MasterSettingUpdateRequest;
import com.cx.workload.entity.MasterSetting;
import com.cx.workload.mapper.MasterSettingMapper;
import com.cx.workload.service.MasterSettingService;
import com.cx.workload.utils.PaginationUtils;
import com.cx.workload.utils.constants.MessageConstants;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MasterSettingServiceImpl implements MasterSettingService {

    private final MasterSettingMapper masterSettingMapper;

    @Transactional
    @Override
    public void createMasterSetting(MasterSettingCreateRequest request) {
        if (masterSettingMapper.existsByCodeAndGroupCode(request.getCode(), request.getGroupCode(), null)) {
            throw new InvalidException(MessageConstants.MASTER_SETTING.CODE_EXISTS);
        }

        var masterSetting = new MasterSetting();
        masterSetting.setGroupCode(request.getGroupCode());
        masterSetting.setCode(request.getCode());
        masterSetting.setValue(request.getValue());
        masterSetting.setDescription(request.getDescription());
        masterSetting.preInsert();

        masterSettingMapper.insert(masterSetting);
    }

    @Override
    public MasterSetting getMasterSettingById(Long id) {
        return masterSettingMapper.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                MessageConstants.MASTER_SETTING.NOT_FOUND_BY_ID.code(),
                                MessageConstants.MASTER_SETTING.NOT_FOUND_BY_ID.messageCode(),
                                new String[]{id.toString()}
                        )
                );
    }

    // Deprecated: code is no longer unique, use getMasterSettingsByGroupCode instead
    // @Override
    // public MasterSetting getMasterSettingByCode(String code) {
    //     return masterSettingMapper.findByCode(code)
    //             .orElseThrow(() ->
    //                     new ResourceNotFoundException(
    //                             MessageConstants.MASTER_SETTING.NOT_FOUND_BY_CODE.code(),
    //                             MessageConstants.MASTER_SETTING.NOT_FOUND_BY_CODE.messageCode(),
    //                             new String[]{code}
    //                     )
    //             );
    // }

    @Override
    public List<MasterSetting> getMasterSettingsByGroupCode(String groupCode, String code, String value) {
        return masterSettingMapper.findByGroupCodeAndCodeAndValue(groupCode, code, value);
    }

    @Override
    public PageResponse<MasterSetting> getAllMasterSettings(GetAllMasterSettingRequest request) {
        var totalElements = masterSettingMapper.count(request);
        return new PageResponse<>(
                masterSettingMapper.findAll(request),
                totalElements,
                PaginationUtils.calculateTotalPages(totalElements, request.getSize())
        );
    }

    @Override
    @Transactional
    public void updateMasterSetting(Long id, MasterSettingUpdateRequest request) {
        var masterSetting = masterSettingMapper.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                MessageConstants.MASTER_SETTING.NOT_FOUND_BY_ID.code(),
                                MessageConstants.MASTER_SETTING.NOT_FOUND_BY_ID.messageCode(),
                                new String[]{id.toString()}
                        )
                );

        if (masterSettingMapper.existsByCodeAndGroupCode(request.getCode(), request.getGroupCode(), id)) {
            throw new InvalidException(MessageConstants.MASTER_SETTING.CODE_EXISTS);
        }

        masterSetting.setGroupCode(request.getGroupCode());
        masterSetting.setCode(request.getCode());
        masterSetting.setValue(request.getValue());
        masterSetting.setDescription(request.getDescription());
        masterSetting.preUpdate();

        masterSettingMapper.update(masterSetting);
    }

    @Override
    @Transactional
    public void deleteMasterSetting(Long id) {
        masterSettingMapper.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                MessageConstants.MASTER_SETTING.NOT_FOUND_BY_ID.code(),
                                MessageConstants.MASTER_SETTING.NOT_FOUND_BY_ID.messageCode(),
                                new String[]{id.toString()}
                        )
                );

        masterSettingMapper.deleteById(id);
    }

}
