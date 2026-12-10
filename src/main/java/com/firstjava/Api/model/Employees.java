package com.firstjava.Api.model;

import jakarta.persistence.*;
import lombok.Data;



@Entity
@Table(name= "employees")
@Data
public class Employees {
	
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "first_name")
    private String firstName;

    @Column(name = "last_name")
    private String lastName;

    private String mail;

    private String password;
    
    @Enumerated(EnumType.STRING)
    private Role role = Role.EMPLOYEE;
    
    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;
}
