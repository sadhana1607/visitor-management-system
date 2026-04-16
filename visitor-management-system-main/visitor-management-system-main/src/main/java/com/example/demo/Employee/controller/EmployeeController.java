package com.example.demo.Employee.controller;

import com.example.demo.Employee.dto.request.EmployeeRequest;
import com.example.demo.Employee.dto.response.EmployeeResponse;
import com.example.demo.Employee.service.EmployeeService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employee")
@CrossOrigin("*")
public class EmployeeController {

    private final EmployeeService employeeService;

    // ✅ Constructor Injection
    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    // ✅ ADD EMPLOYEE
    @PostMapping("/add")
    public EmployeeResponse addEmployee(@RequestBody EmployeeRequest request) {
        return employeeService.saveEmployee(request);
    }

    // ✅ GET ALL EMPLOYEES
    @GetMapping("/all")
    public List<EmployeeResponse> getAllEmployees() {
        return employeeService.getAllEmployees();
    }

    // ✅ GET EMPLOYEE BY ID
    @GetMapping("/{id}")
    public EmployeeResponse getEmployeeById(@PathVariable Long id) {
        return employeeService.getEmployeeById(id);
    }

    // ✅ UPDATE EMPLOYEE
    @PutMapping("/update/{id}")
    public EmployeeResponse updateEmployee(
            @PathVariable Long id,
            @RequestBody EmployeeRequest request) {

        return employeeService.updateEmployee(id, request);
    }

    // ✅ DELETE EMPLOYEE
    @DeleteMapping("/delete/{id}")
    public String deleteEmployee(@PathVariable Long id) {
        return employeeService.deleteEmployee(id);
    }
}