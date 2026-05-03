package com.vti.hoc_spring.controller;

import com.vti.hoc_spring.entity.Department;
import com.vti.hoc_spring.form.DepartmentCreatingForm;
import com.vti.hoc_spring.service.IDepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class DepartmentController {
    @Autowired
    private IDepartmentService departmentService;
   @GetMapping ("api/v1/hello")
   public ResponseEntity<?> hello(){
       return new ResponseEntity<>("hello worll", HttpStatus.OK);
   }
   @GetMapping ("api/v1/Department")
   public ResponseEntity<?> findAllDepartment(){
        return new ResponseEntity<>(departmentService.findAllDepartment(), HttpStatus.OK);
    }
    @GetMapping ("api/v1/Department/{id}")
    public ResponseEntity<?> findById(@PathVariable Integer id){
        return new ResponseEntity<>(departmentService.findDepartmentById(id), HttpStatus.OK);
    }
    @GetMapping ("api/v1/Department/findByName/{name}")
    public ResponseEntity<?> fillByName(@PathVariable String name){
       //lấy ra 1 deprtment
        return new ResponseEntity<>(departmentService.findDepartmentByName(name), HttpStatus.OK);
    }
//xóa theo id

    @DeleteMapping("api/v1/Department/{id}")
    public ResponseEntity<?> deleteById(@PathVariable Integer id){
       //xóa department
        departmentService.deleteById(id);
        return new ResponseEntity<>("xóa thành công",HttpStatus.OK);
    }
    // them
    @PostMapping("api/v1/Department")
    public ResponseEntity<?> create(@RequestBody DepartmentCreatingForm form){
        //xóa department
        departmentService.create(form);
        return new ResponseEntity<>("tạo thành công",HttpStatus.OK);
    }
}
