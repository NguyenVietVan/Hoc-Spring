package com.vti.hoc_spring.service;

import com.vti.hoc_spring.entity.Account;
import com.vti.hoc_spring.entity.Department;

import java.util.List;

public interface IAccountService {
    List<Account> findAllAccount();
    Account findByAccountUserName(String userName);
    void deleteById(Integer id);
    void create(Account account);
    Account findAccountById(Integer id);
}
