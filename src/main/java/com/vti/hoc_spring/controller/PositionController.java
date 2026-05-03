package com.vti.hoc_spring.controller;

import com.vti.hoc_spring.entity.PositionName;
import com.vti.hoc_spring.form.DepartmentCreatingForm;
import com.vti.hoc_spring.form.PositionCreatingForm;
import com.vti.hoc_spring.service.IPositionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class PositionController {
    @Autowired
    private IPositionService positionService;
    @GetMapping("api/v1/Position")
    public ResponseEntity<?> findAllDepartment(){
        return new ResponseEntity<>(positionService.findAllPosition(), HttpStatus.OK);
    }
    @GetMapping ("api/v1/Position/{id}")
    public ResponseEntity<?> findById(@PathVariable Integer id){
        return new ResponseEntity<>(positionService.findPositionById(id), HttpStatus.OK);
    }
    @GetMapping ("api/v1/Position/findByName/{name}")
    public ResponseEntity<?> fillByName(@PathVariable PositionName name){
      // lỗi k map ENUM, do truyền vào là String
        return new ResponseEntity<>(positionService.findByPositionName(name), HttpStatus.OK);
    }
    @PostMapping("api/v1/Position")
    public ResponseEntity<?> create(@RequestBody PositionCreatingForm form){
        //xóa department
        positionService.create(form);
        return new ResponseEntity<>("tạo thành công",HttpStatus.OK);
    }
}
