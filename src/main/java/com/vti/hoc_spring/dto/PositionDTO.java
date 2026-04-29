package com.vti.hoc_spring.dto;
import com.vti.hoc_spring.entity.Position;
import com.vti.hoc_spring.entity.PositionName;
import lombok.Data;

@Data
public class PositionDTO {
    private PositionName positionName;

    public PositionDTO(Position position) {
        this.positionName = position.getPositionName();
    }
}
