package com.vti.hoc_spring.service.impl;

import com.vti.hoc_spring.entity.Account;
import com.vti.hoc_spring.entity.Department;
import com.vti.hoc_spring.repository.IAccountRepository;
import com.vti.hoc_spring.service.IAccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class AccountService implements IAccountService {
    @Autowired
    private IAccountRepository accountRepository;
    @Override
    public List<Account> findAllAccount() {
        return accountRepository.findAll();
    }
    @Override
    public Account findByAccountUserName(String userName) {
        return accountRepository.findByUserName(userName);
    }

    @Override
    public void deleteById(Integer id) {
        accountRepository.deleteById(id);
    }

    @Override
    public void create(Account account) {
        accountRepository.save(account);

    }

    @Override
    public Account findAccountById(Integer id) {
        return accountRepository.findById(id).get();
    }
}
