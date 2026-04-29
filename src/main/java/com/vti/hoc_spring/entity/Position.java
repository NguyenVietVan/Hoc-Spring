package com.vti.hoc_spring.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "position")
@Data
public class Position {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Enumerated(EnumType.STRING)
    @Column(name = "position_name")
    private PositionName positionName;
//    private Integer id;
//    private String positionName;
}
