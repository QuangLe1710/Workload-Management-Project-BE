package com.cx.workload.controller.v0;

import com.cx.workload.domain.request.GetAllMasterSettingRequest;
import com.cx.workload.domain.request.MasterSettingCreateRequest;
import com.cx.workload.domain.request.MasterSettingUpdateRequest;
import jakarta.validation.Valid;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/api/v0/master-settings")
public interface MasterSettingController {
    
    @PostMapping
    ResponseEntity<?> createMasterSetting(@Valid @RequestBody MasterSettingCreateRequest request);

    @GetMapping("/id/{id}")
    ResponseEntity<?> getMasterSettingById(@PathVariable Long id);

    // Deprecated: code is no longer unique, use getMasterSettingsByGroupCode instead
    // @GetMapping("/code/{code}")
    // ResponseEntity<?> getMasterSettingByCode(@PathVariable String code);

    @GetMapping("/group/{groupCode}")
    ResponseEntity<?> getMasterSettingsByGroupCode(@PathVariable String groupCode,
                                                   @RequestParam(required = false) String code,
                                                   @RequestParam(required = false) String value);

    @GetMapping
    ResponseEntity<?> getAllMasterSettings(@ParameterObject GetAllMasterSettingRequest request);

    @PutMapping("/{id}")
    ResponseEntity<?> updateMasterSetting(@PathVariable Long id, @Valid @RequestBody MasterSettingUpdateRequest request);

    @DeleteMapping("/{id}")
    ResponseEntity<?> deleteMasterSetting(@PathVariable Long id);

}
