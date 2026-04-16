package com.example.demo.Employee.service;

import com.example.demo.Employee.dto.request.EmployeeRequest;
import com.example.demo.Employee.dto.response.EmployeeResponse;
import com.example.demo.Employee.entity.Employee;
import com.example.demo.Employee.entity.Role;
import com.example.demo.Employee.repository.EmployeeRepository;
import com.example.demo.organization.model.Organization;
import com.example.demo.organization.Repository.OrganizationRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmployeeService {

    private final EmployeeRepository repo;
    private final OrganizationRepository organizationRepo;

    // Constructor Injection
    public EmployeeService(EmployeeRepository repo,
                           OrganizationRepository organizationRepo) {
        this.repo = repo;
        this.organizationRepo = organizationRepo;
    }

    // =========================
    // ✅ ADD EMPLOYEE
    // =========================
    public EmployeeResponse saveEmployee(EmployeeRequest request) {

        Employee employee = new Employee();
        employee.setName(request.getName());
        employee.setEmail(request.getEmail());
        employee.setPassword(request.getPassword());

        // 👇 ROLE SET
        employee.setRole(Role.valueOf(request.getRole()));

        // 👇 ORGANIZATION SET
        Organization org = organizationRepo.findById(request.getOrganizationId())
                .orElseThrow(() -> new RuntimeException("Organization not found"));

        employee.setOrganization(org);

        Employee saved = repo.save(employee);

        return new EmployeeResponse(
                saved.getId(),
                saved.getName(),
                saved.getEmail(),
                saved.getRole().toString()
        );
    }

    // =========================
    // ✅ GET ALL EMPLOYEES
    // =========================
    public List<EmployeeResponse> getAllEmployees() {
        return repo.findAll()
                .stream()
                .map(emp -> new EmployeeResponse(
                        emp.getId(),
                        emp.getName(),
                        emp.getEmail(),
                        emp.getRole().toString()
                ))
                .collect(Collectors.toList());
    }

    // =========================
    // ✅ GET EMPLOYEE BY ID
    // =========================
    public EmployeeResponse getEmployeeById(Long id) {
        return repo.findById(id)
                .map(emp -> new EmployeeResponse(
                        emp.getId(),
                        emp.getName(),
                        emp.getEmail(),
                        emp.getRole().toString()
                ))
                .orElse(null);
    }

    // =========================
    // ✅ UPDATE EMPLOYEE
    // =========================
    public EmployeeResponse updateEmployee(Long id, EmployeeRequest request) {

        return repo.findById(id)
                .map(emp -> {

                    emp.setName(request.getName());
                    emp.setEmail(request.getEmail());
                    emp.setPassword(request.getPassword());

                    // 👇 ROLE UPDATE
                    emp.setRole(Role.valueOf(request.getRole()));

                    // 👇 ORGANIZATION UPDATE
                    Organization org = organizationRepo.findById(request.getOrganizationId())
                            .orElseThrow(() -> new RuntimeException("Organization not found"));

                    emp.setOrganization(org);

                    Employee updated = repo.save(emp);

                    return new EmployeeResponse(
                            updated.getId(),
                            updated.getName(),
                            updated.getEmail(),
                            updated.getRole().toString()
                    );
                })
                .orElse(null);
    }

    // =========================
    // ✅ DELETE EMPLOYEE
    // =========================
    public String deleteEmployee(Long id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return "Employee deleted successfully!";
        } else {
            return "Employee not found!";
        }
    }
}