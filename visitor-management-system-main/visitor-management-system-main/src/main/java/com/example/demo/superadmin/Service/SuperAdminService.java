package com.example.demo.superadmin.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.user.model.Role;
import com.example.demo.user.model.User;
import com.example.demo.user.repository.UserRepository;

import com.example.demo.organization.model.Organization;
import com.example.demo.organization.Repository.OrganizationRepository;

import com.example.demo.superadmin.dto.request.OrgRequest;

@Service
public class SuperAdminService {

    @Autowired
    private OrganizationRepository orgRepo;

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private PasswordEncoder encoder;

    // ✅ METHOD START
    public String createOrganization(OrgRequest request) {

        try {
            // 🔍 DEBUG PRINTS
            System.out.println("Full Request: " + request);
            System.out.println("Admin Email: " + request.getAdminEmail());
            System.out.println("Admin Password: " + request.getAdminPassword());

            // ✅ Create User
            User user = new User();
            user.setEmail(request.getAdminEmail());
            user.setPassword(encoder.encode(request.getAdminPassword()));
            user.setRole(Role.ORG_ADMIN);

            userRepo.save(user);

            // ✅ Create Organization
            Organization org = new Organization();
            org.setName(request.getName());
            org.setAddress(request.getAddress());
            org.setType(request.getType());
            org.setEmail(request.getEmail());
            org.setPhone(request.getPhone());
            org.setUser(user);

            orgRepo.save(org);

            return "Organization Created Successfully";

        } catch (Exception e) {
            e.printStackTrace();   // 🔥 shows real error
            return "Error: " + e.getMessage();
        }
    }
}