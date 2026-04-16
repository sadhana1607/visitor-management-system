package com.example.demo.Employee.entity;

import com.example.demo.organization.model.Organization;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "visitor_request")
public class VisitorRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String visitorName;
    private String phone;
    private String purpose;
    private String visitDate;
    private String passCode;

    // 👇 Employee relation
    @ManyToOne
    @JoinColumn(name = "employee_id")
    private Employee employee;

    // 👇 Organization relation (CLEAN IMPORT VERSION)
    @ManyToOne
    @JoinColumn(name = "organization_id")
    private Organization organization;
}