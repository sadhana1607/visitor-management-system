package com.visitor.management.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class VisitorRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String visitorName;
    private String phone;
    private String purpose;
    private String visitDate;

    private String passCode;

    @ManyToOne
    @JoinColumn(name = "employee_id")
    private Employee employee;
}