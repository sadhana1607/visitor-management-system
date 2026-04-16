package com.example.demo.Employee.entity;

import com.example.demo.organization.model.Organization;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "employee")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private String password;

    // 👇 Organization relation
    @ManyToOne
    @JoinColumn(name = "organization_id")
    private Organization organization;

    // 👇 ROLE BASED SYSTEM (EMPLOYEE / SECURITY)
    @Enumerated(EnumType.STRING)
    private Role role;
}