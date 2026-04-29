package com.vti.hoc_spring.repository;

import com.vti.hoc_spring.entity.Department;
import com.vti.hoc_spring.entity.Position;
import com.vti.hoc_spring.entity.PositionName;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface IPositionRepository extends JpaRepository<Position, Integer> {
    Optional<Position> findByPositionName(PositionName name);
}
