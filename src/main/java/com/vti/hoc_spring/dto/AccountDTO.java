package com.vti.hoc_spring.dto;

import com.vti.hoc_spring.entity.Account;
import jakarta.persistence.Column;
import lombok.Data;

@Data
public class AccountDTO {// aarn di cac thong tin quan trong hoac ko can thiet
    private Integer id;
    private String email;
    private String userName;
    private String fullName;
    private  String departmentName;
    private  String positionName;

    public AccountDTO(Account account) {
        this.id = account.getId();
        this.email = account.getEmail();
        this.userName = account.getUserName();
        this.fullName = account.getFullName();
        this.departmentName = account.getDepartment().getDepartmentName();
        this.positionName = account.getPosition().getPositionName().name();
    }
}
