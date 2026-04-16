package com.example.demo.superadmin.dto.request;

import lombok.Data;

@Data
public class OrgRequest {

    private String name;
    private String address;
    private String type;
    private String email;
    private String phone;

    private String adminEmail;
    private String adminPassword;
}