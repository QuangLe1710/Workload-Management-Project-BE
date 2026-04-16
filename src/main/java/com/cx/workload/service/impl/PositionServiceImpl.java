package com.cx.workload.service.impl;

import com.cx.workload.config.exception.InvalidException;
import com.cx.workload.domain.request.PositionCreateRequest;
import com.cx.workload.domain.request.PositionUpdateRequest;
import com.cx.workload.entity.Position;
import com.cx.workload.mapper.EmployeeMapper;
import com.cx.workload.mapper.PositionMapper;
import com.cx.workload.service.PositionService;
import com.cx.workload.utils.constants.MessageConstants;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PositionServiceImpl implements PositionService {

    private final PositionMapper positionMapper;
    private final EmployeeMapper employeeMapper;

    @Override
    public List<Position> getAllPositions() {
        return positionMapper.findAll();
    }

    @Override
    @Transactional
    public void createPosition(PositionCreateRequest request) {
        if (positionMapper.existsByName(request.getName(), null))
            throw new InvalidException(
                    MessageConstants.POSITION.NAME_EXISTS.code(),
                    MessageConstants.POSITION.NAME_EXISTS.messageCode()
            );

        Position position = new Position();
        position.setName(request.getName());
        position.setCode(request.getName().toLowerCase());
        position.preInsert();
        positionMapper.insert(position);
    }

    @Override
    @Transactional
    public void updatePosition(Long id, PositionUpdateRequest request) {
        var position = positionMapper.findById(id)
                .orElseThrow(() -> new InvalidException(
                        MessageConstants.POSITION.POSITION_NOT_EXIST.code(),
                        MessageConstants.POSITION.POSITION_NOT_EXIST.messageCode()
                ));

        if (positionMapper.existsByName(request.getName(), id))
            throw new InvalidException(
                    MessageConstants.POSITION.NAME_EXISTS.code(),
                    MessageConstants.POSITION.NAME_EXISTS.messageCode()
            );

        position.setName(request.getName());
        position.setCode(request.getName().toLowerCase());
        position.preUpdate();
        positionMapper.update(position);
    }

    @Override
    @Transactional
    public void deletePosition(Long id) {
        var position = positionMapper.findById(id)
                .orElseThrow(() -> new InvalidException(
                        MessageConstants.POSITION.POSITION_NOT_EXIST.code(),
                        MessageConstants.POSITION.POSITION_NOT_EXIST.messageCode()
                ));

        position.softDelete();
        employeeMapper.nullifyPositionByPositionId(id);
        positionMapper.update(position);
    }
}
