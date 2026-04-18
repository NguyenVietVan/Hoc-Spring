package com.vti.hoc_spring.repository;

import com.vti.hoc_spring.entity.Account;
import com.vti.hoc_spring.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IAccountRepository extends JpaRepository<Account, Integer> {
    Account findByUserName(String userName);

}
