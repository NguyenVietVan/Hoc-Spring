package com.vti.hoc_spring.repository;

import com.vti.hoc_spring.entity.Account;
import com.vti.hoc_spring.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface IAccountRepository extends JpaRepository<Account, Integer> {
    Optional<Account> findByUserName(String userName);

}
