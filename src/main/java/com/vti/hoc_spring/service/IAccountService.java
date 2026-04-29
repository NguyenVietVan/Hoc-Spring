package com.vti.hoc_spring.service;

import com.vti.hoc_spring.dto.AccountDTO;
import com.vti.hoc_spring.entity.Account;
import com.vti.hoc_spring.entity.Department;
import com.vti.hoc_spring.form.AccountCreatingForm;

import java.util.List;

public interface IAccountService {
    List<AccountDTO> findAllAccount();
    AccountDTO findByAccountUserName(String userName);
    void deleteById(Integer id);
    void create(AccountCreatingForm form);
    AccountDTO findAccountById(Integer id);
}
