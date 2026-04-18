package com.vti.hoc_spring.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "account")
@Data
public class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "account_id")
    private Integer id;
    @Column(name = "email", nullable = false, unique = true)
    private String email;
    @Column(name = "username", nullable = false, unique = true)
    private String userName;
    @Column(name = "full_name", nullable = false)
    private String fullName;
    @ManyToOne
    @JoinColumn(name = "department_id", nullable = false)
    private Department department;
//    @ManyToOne
//    @JoinColumn(name = "position_id", nullable = false)
//    private Position position;

}
