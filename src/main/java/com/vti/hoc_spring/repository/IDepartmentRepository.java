package com.vti.hoc_spring.repository;

import com.vti.hoc_spring.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IDepartmentRepository extends JpaRepository<Department, Integer> {
    Department findByDepartmentName(String name);
}
