package com.example.demo.Employee.repository;

import com.example.demo.Employee.entity.Employee;
import com.example.demo.organization.model.Organization;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    // =========================
    // ✅ LOGIN
    // =========================
    Employee findByEmailAndPassword(String email, String password);

    // =========================
    // ✅ FIND BY EMAIL
    // =========================
    Employee findByEmail(String email);

    // =========================
    // ✅ OPTIONAL: Organization wise employees
    // (ONLY works if Employee entity has organization mapping)
    // =========================
    List<Employee> findByOrganization(Organization organization);

    // OR direct by id
    List<Employee> findByOrganizationId(Long organizationId);
}