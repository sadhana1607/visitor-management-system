package com.visitor.management.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.visitor.management.entity.Employee;
import com.visitor.management.repository.EmployeeRepository;

@RestController
@CrossOrigin
@RequestMapping("/api")
public class AuthController {

    @Autowired
    private EmployeeRepository repo;

    @PostMapping("/login")
    public Employee login(@RequestBody Employee emp) {
        return repo.findByEmailAndPassword(emp.getEmail(), emp.getPassword());
    }
}