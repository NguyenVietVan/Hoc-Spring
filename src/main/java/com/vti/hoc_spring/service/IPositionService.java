package com.vti.hoc_spring.service;

import com.vti.hoc_spring.dto.PositionDTO;
import com.vti.hoc_spring.entity.Position;
import com.vti.hoc_spring.entity.PositionName;

import java.util.List;

public interface IPositionService {
    List<PositionDTO> findAllPosition();
    PositionDTO findPositionById(Integer id);
    PositionDTO findByPositionName (PositionName name);
}
