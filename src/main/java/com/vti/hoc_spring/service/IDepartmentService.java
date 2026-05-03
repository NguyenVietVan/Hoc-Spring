package com.vti.hoc_spring.service;

import com.vti.hoc_spring.dto.DepartmentDTO;
import com.vti.hoc_spring.entity.Department;
import com.vti.hoc_spring.form.DepartmentCreatingForm;

import java.util.List;

public interface IDepartmentService {
    List<DepartmentDTO> findAllDepartment();
    DepartmentDTO findDepartmentById(Integer id);
    DepartmentDTO findDepartmentByName(String name);
    void deleteById(Integer id);
    void create(DepartmentCreatingForm form);

}

// them APi lien quan den posstion
// ca API tra ra  entity thif trar ra DTO
// voi api them hhoac upodate thi phai chuen bofy ve form
