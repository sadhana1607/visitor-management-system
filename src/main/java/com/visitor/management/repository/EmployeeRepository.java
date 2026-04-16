package com.visitor.management.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.visitor.management.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    Employee findByEmailAndPassword(String email, String password);
}