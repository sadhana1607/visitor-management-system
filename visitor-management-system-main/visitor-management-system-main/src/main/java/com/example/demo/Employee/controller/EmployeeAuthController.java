package com.example.demo.Employee.controller;

import com.example.demo.Employee.dto.request.LoginRequest;
import com.example.demo.Employee.dto.response.LoginResponse;
import com.example.demo.Employee.entity.Employee;
import com.example.demo.Employee.repository.EmployeeRepository;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/employee")
@CrossOrigin("*")
public class EmployeeAuthController {

    private final EmployeeRepository repo;

    // ✅ Constructor Injection
    public EmployeeAuthController(EmployeeRepository repo) {
        this.repo = repo;
    }

    // ✅ EMPLOYEE LOGIN API
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {

        Employee employee = repo.findByEmailAndPassword(
                request.getEmail(),
                request.getPassword()
        );

        if (employee != null) {
            LoginResponse response = new LoginResponse(
                    employee.getId(),
                    employee.getName(),
                    employee.getEmail(),
                    "Login Successful"
            );
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Invalid Email or Password");
        }
    }
}