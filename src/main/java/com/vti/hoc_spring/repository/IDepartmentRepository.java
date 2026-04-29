package com.vti.hoc_spring.repository;
import java.util.Optional;
import com.vti.hoc_spring.dto.DepartmentDTO;
import com.vti.hoc_spring.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IDepartmentRepository extends JpaRepository<Department, Integer> {
    Optional<Department> findByDepartmentName(String name);
}
