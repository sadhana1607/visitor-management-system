package com.example.demo.Employee.repository;

import com.example.demo.Employee.entity.VisitorRequest;
import com.example.demo.Employee.entity.Employee;
import com.example.demo.organization.model.Organization;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VisitorRequestRepository extends JpaRepository<VisitorRequest, Long> {

    // =========================
    // ✅ Find by Employee
    // =========================
    List<VisitorRequest> findByEmployee(Employee employee);

    List<VisitorRequest> findByEmployeeId(Long employeeId);

    // =========================
    // ✅ Find by Organization
    // =========================
    List<VisitorRequest> findByOrganization(Organization organization);

    List<VisitorRequest> findByOrganizationId(Long organizationId);

    // =========================
    // ✅ Find by Phone (optional useful)
    // =========================
    List<VisitorRequest> findByPhone(String phone);

    // =========================
    // ✅ Find by PassCode (OTP / Security use)
    // =========================
    VisitorRequest findByPassCode(String passCode);
}