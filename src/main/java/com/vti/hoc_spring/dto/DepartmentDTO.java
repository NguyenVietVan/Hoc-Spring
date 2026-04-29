package com.vti.hoc_spring.dto;
import com.vti.hoc_spring.entity.Department;
import lombok.Data;

@Data
public class DepartmentDTO {
    private String departmentName;

    public DepartmentDTO(Department department) {
        this.departmentName = department.getDepartmentName();
    }
}
