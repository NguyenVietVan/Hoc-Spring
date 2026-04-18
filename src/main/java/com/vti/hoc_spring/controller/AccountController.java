package com.vti.hoc_spring.controller;

import com.vti.hoc_spring.entity.Account;
import com.vti.hoc_spring.entity.Department;
import com.vti.hoc_spring.service.IAccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class AccountController {
    @Autowired
    private IAccountService accountService;
    @GetMapping("api/v1/account")
    public ResponseEntity<?> findAllAccount(){
        return new ResponseEntity<>(accountService.findAllAccount(), HttpStatus.OK);
    }
    @GetMapping ("api/v1/account/findByName/{userName}")
    public ResponseEntity<?> fillByName(@PathVariable String userName){
        //lấy ra 1 Acc
        return new ResponseEntity<>(accountService.findByAccountUserName(userName), HttpStatus.OK);
    }
    @GetMapping ("api/v1/account/{id}")
    public ResponseEntity<?> fillById(@PathVariable Integer id){
        //lấy ra 1 Acc
        return new ResponseEntity<>(accountService.findAccountById(id), HttpStatus.OK);
    }
    @DeleteMapping("api/v1/account/{id}")
    public ResponseEntity<?> deleteById(@PathVariable Integer id){
        //xóa department
        accountService.deleteById(id);
        return new ResponseEntity<>("xóa thành công",HttpStatus.OK);
    }
    // them
    @PostMapping("api/v1/account")
    public ResponseEntity<?> create(@RequestBody Account account){
        //xóa department
        accountService.create(account);
        return new ResponseEntity<>("tạo thành công",HttpStatus.OK);
    }
}
