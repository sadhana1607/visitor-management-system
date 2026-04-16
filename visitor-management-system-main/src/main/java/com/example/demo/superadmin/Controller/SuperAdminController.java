package com.example.demo.superadmin.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.superadmin.dto.request.OrgRequest;
import com.example.demo.superadmin.Service.SuperAdminService;
import com.example.demo.user.model.User;
import com.example.demo.user.model.Role;

import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("/api/superadmin")
public class SuperAdminController {

    @Autowired
    private SuperAdminService service;

    @PostMapping("/create-org")
    public String createOrg(@RequestBody OrgRequest request,
                            HttpSession session) {

        User user = (User) session.getAttribute("user");

        if (user == null) {
            throw new RuntimeException("Please login first");
        }

        if (user.getRole() != Role.SUPER_ADMIN) {
            throw new RuntimeException("Access Denied");
        }

        return service.createOrganization(request);
    }


}