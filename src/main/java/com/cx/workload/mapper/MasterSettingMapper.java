package com.cx.workload.mapper;

import com.cx.workload.domain.request.GetAllMasterSettingRequest;
import com.cx.workload.entity.MasterSetting;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Optional;

@Mapper
public interface MasterSettingMapper {

    Optional<MasterSetting> findById(@Param("id") Long id);

    // Deprecated: code is no longer unique, use findByGroupCode instead
    // Optional<MasterSetting> findByCode(@Param("code") String code);

    List<MasterSetting> findByGroupCode(@Param("groupCode") String groupCode, @Param("code") String code);

    List<MasterSetting> findByGroupCodeAndCodeAndValue(@Param("groupCode") String groupCode, @Param("code") String code, @Param("value") String value);

    boolean existsByCodeAndGroupCode(@Param("code") String code, @Param("groupCode") String groupCode, @Param("id") Long id);

    int insert(MasterSetting masterSetting);

    void update(@Param("masterSetting") MasterSetting masterSetting);

    void deleteById(@Param("id") Long id);

    List<MasterSetting> findAll(GetAllMasterSettingRequest request);

    int count(GetAllMasterSettingRequest request);

}
