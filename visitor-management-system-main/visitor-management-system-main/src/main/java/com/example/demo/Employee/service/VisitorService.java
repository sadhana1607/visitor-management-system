package com.example.demo.Employee.service;

import com.example.demo.Employee.entity.Employee;
import com.example.demo.Employee.entity.VisitorRequest;
import com.example.demo.Employee.repository.EmployeeRepository;
import com.example.demo.Employee.repository.VisitorRequestRepository;
import com.example.demo.organization.model.Organization;
import com.example.demo.organization.Repository.OrganizationRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class VisitorService {

    private final VisitorRequestRepository visitorRepo;
    private final EmployeeRepository employeeRepo;
    private final OrganizationRepository organizationRepo;

    public VisitorService(VisitorRequestRepository visitorRepo,
                          EmployeeRepository employeeRepo,
                          OrganizationRepository organizationRepo) {
        this.visitorRepo = visitorRepo;
        this.employeeRepo = employeeRepo;
        this.organizationRepo = organizationRepo;
    }

    // =========================
    // CREATE VISITOR REQUEST
    // =========================
    public VisitorRequest createRequest(Long employeeId,
                                        Long organizationId,
                                        VisitorRequest req) {

        Employee emp = employeeRepo.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        Organization org = organizationRepo.findById(organizationId)
                .orElseThrow(() -> new RuntimeException("Organization not found"));

        req.setEmployee(emp);
        req.setOrganization(org);

        req.setPassCode(generatePassCode());

        return visitorRepo.save(req);
    }

    // =========================
    // GET ALL
    // =========================
    public List<VisitorRequest> getAllVisitors() {
        return visitorRepo.findAll();
    }

    // =========================
    // GET BY ID
    // =========================
    public VisitorRequest getById(Long id) {
        return visitorRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Visitor not found"));
    }

    // =========================
    // UPDATE
    // =========================
    public VisitorRequest update(Long id, VisitorRequest req) {

        VisitorRequest v = visitorRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Visitor not found"));

        v.setVisitorName(req.getVisitorName());
        v.setPhone(req.getPhone());
        v.setPurpose(req.getPurpose());

        return visitorRepo.save(v);
    }

    // =========================
    // DELETE
    // =========================
    public void delete(Long id) {
        visitorRepo.deleteById(id);
    }

    // =========================
    // PASSCODE
    // =========================
    private String generatePassCode() {
        return "VGMS-" + UUID.randomUUID()
                .toString()
                .substring(0, 4)
                .toUpperCase();
    }
}