package com.vti.hoc_spring.service.impl;

import com.vti.hoc_spring.dto.AccountDTO;
import com.vti.hoc_spring.dto.DepartmentDTO;
import com.vti.hoc_spring.entity.Account;
import com.vti.hoc_spring.entity.Department;
import com.vti.hoc_spring.entity.Position;
import com.vti.hoc_spring.form.AccountCreatingForm;
import com.vti.hoc_spring.repository.IAccountRepository;
import com.vti.hoc_spring.repository.IDepartmentRepository;
import com.vti.hoc_spring.repository.IPositionRepository;
import com.vti.hoc_spring.service.IAccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class AccountService implements IAccountService {
    @Autowired
    private IAccountRepository accountRepository;
    @Autowired
    private IDepartmentRepository departmentRepository;
    @Autowired
    private IPositionRepository positionRepository;
    @Override
    public List<AccountDTO> findAllAccount() {
        List<Account> accounts = accountRepository.findAll();
        List<AccountDTO> dtos = new ArrayList<>();
        for (Account acc: accounts) {
            AccountDTO accDTO = new AccountDTO(acc);
            dtos.add(accDTO);
        }
        return dtos;
    }
    @Override
    public AccountDTO findByAccountUserName(String userName) {
        Optional<Account> optional = accountRepository.findByUserName(userName);
        Account account = optional.get();
        return new AccountDTO(account);
    }
    @Override
    public AccountDTO findAccountById(Integer id) {
        Optional<Account> optional = accountRepository.findById(id);
        if (optional.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "không có department");
        }
        Account account = optional.get();
        return new AccountDTO(account);
    }
    @Override
    public void deleteById(Integer id) {
        accountRepository.deleteById(id);
    }
    @Override
    public void create(AccountCreatingForm form) {
        // chuyen tu form ve entity
        Account account = new Account();
        account.setEmail(form.getEmail());
        account.setUserName(form.getUserName());
        account.setFullName(form.getFullName());
        // tu form.departmentId vaf posstionId thi phair tim ra doi tuong Department va Position tuong
        // Department department = departmentRepository.findById(form.getDepartmentID()).get();
        Department department = departmentRepository.findById(form.getDepartmentID()).orElse(null);
        if (department == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "không có department");
        }
        // nen co 1 buoc kiem tra xem department co null ko
        account.setDepartment(department);
        // tuong ung voi position
        Position position = positionRepository.findById(form.getPositionID()).orElse(null);
        if (position == null) {
            throw new RuntimeException("Position not found");
        }
        account.setPosition(position);
        // nen co 1 buoc kiem tra xem position co null ko
        accountRepository.save(account);
    }


}
