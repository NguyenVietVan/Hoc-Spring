package com.vti.hoc_spring.service;

import com.vti.hoc_spring.entity.Department;

import java.util.List;

public interface IDepartmentService {
    List<Department> findAllDepartment();
    Department findDepartmentById(Integer id);
    Department findDepartmentByName(String name);
    void deleteById(Integer id);
    void create(Department department);

}
