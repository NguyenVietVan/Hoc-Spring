package com.vti.hoc_spring.service.impl;

import com.vti.hoc_spring.dto.AccountDTO;
import com.vti.hoc_spring.dto.DepartmentDTO;
import com.vti.hoc_spring.entity.Account;
import com.vti.hoc_spring.entity.Department;
import com.vti.hoc_spring.form.DepartmentCreatingForm;
import com.vti.hoc_spring.repository.IDepartmentRepository;
import com.vti.hoc_spring.service.IDepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class DepartmentService implements IDepartmentService {
    @Autowired
    private IDepartmentRepository departmentRepository;
    @Override
    public List<DepartmentDTO> findAllDepartment() {
        List<Department> departments = departmentRepository.findAll();
        List<DepartmentDTO> departmentdtos = new ArrayList<>();
        for (Department dept: departments ){
            DepartmentDTO deptDTO = new DepartmentDTO(dept);
            departmentdtos.add(deptDTO);
        }return departmentdtos;
    }
    @Override
    public DepartmentDTO findDepartmentById(Integer id) {
        Optional<Department> optional = departmentRepository.findById(id);
        if (optional.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "không có department");
        }
        Department department = optional.get();
        return new DepartmentDTO(department);
    }
    @Override
    public DepartmentDTO findDepartmentByName(String name) {
        Optional<Department> optional = departmentRepository.findByDepartmentName(name);
        Department department = optional.get();
        return new DepartmentDTO(department);
    }
    @Override
    public void deleteById(Integer id) {
        departmentRepository.deleteById(id);
    }
    @Override
    public void create(DepartmentCreatingForm form) {
        Department department = new Department();
        department.setDepartmentName(form.getDepartmentName());
        departmentRepository.save(department);
    }
}
