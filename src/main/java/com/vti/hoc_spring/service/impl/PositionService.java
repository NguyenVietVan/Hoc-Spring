package com.vti.hoc_spring.service.impl;

import com.vti.hoc_spring.dto.DepartmentDTO;
import com.vti.hoc_spring.dto.PositionDTO;
import com.vti.hoc_spring.entity.Department;
import com.vti.hoc_spring.entity.Position;
import com.vti.hoc_spring.entity.PositionName;
import com.vti.hoc_spring.form.PositionCreatingForm;
import com.vti.hoc_spring.repository.IPositionRepository;
import com.vti.hoc_spring.service.IPositionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class PositionService implements IPositionService {
    @Autowired
    private IPositionRepository positionRepository;
    @Override
    public List<PositionDTO> findAllPosition() {
        List<Position> positions = positionRepository.findAll();
        List<PositionDTO> positionDTOS = new ArrayList<>();
        for (Position pos:positions) {
            PositionDTO posDTO = new PositionDTO(pos);
            positionDTOS.add(posDTO);
        }
        return positionDTOS;
    }

    @Override
    public PositionDTO findPositionById(Integer id) {
        Optional<Position> optional = positionRepository.findById(id);
        if (optional.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "không có department");
        }
        Position position = optional.get();
        return new PositionDTO(position);
    }



    @Override
    public PositionDTO findByPositionName(PositionName name) {
        Optional<Position> optional = positionRepository.findByPositionName(name);
        Position position = optional.get();
        return new PositionDTO(position);
    }

    @Override
    public void create(PositionCreatingForm form) {
        Position position = new Position();
        position.setPositionName(form.getPositionName());
        positionRepository.save(position);
    }
}
