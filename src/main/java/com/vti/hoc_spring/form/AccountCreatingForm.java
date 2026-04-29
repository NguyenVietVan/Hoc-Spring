package com.vti.hoc_spring.form;

import lombok.Data;

@Data
public class AccountCreatingForm {
    private String email;
    private String userName;
    private String fullName;
    private  Integer departmentID;
    private  Integer positionID;
}
