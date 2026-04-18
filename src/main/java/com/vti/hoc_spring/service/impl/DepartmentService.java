package com.vti.hoc_spring.service.impl;

import com.vti.hoc_spring.entity.Department;
import com.vti.hoc_spring.repository.IDepartmentRepository;
import com.vti.hoc_spring.service.IDepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class DepartmentService implements IDepartmentService {
    @Autowired
    private IDepartmentRepository departmentRepository;
    @Override
    public List<Department> findAllDepartment() {
        return departmentRepository.findAll();
    }
    @Override
    public Department findDepartmentById(Integer id) {

        return departmentRepository.findById(id).get();
    }
    @Override
    public Department findDepartmentByName(String name) {
        return departmentRepository.findByDepartmentName(name);
    }
    @Override
    public void deleteById(Integer id) {
        departmentRepository.deleteById(id);
    }
    @Override
    public void create(Department department) {
        departmentRepository.save(department);
    }
}
