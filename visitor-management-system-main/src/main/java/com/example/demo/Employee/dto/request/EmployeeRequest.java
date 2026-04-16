package com.example.demo.Employee.dto.request;

public class EmployeeRequest {

    private String email;
    private String name;
    private String password;

    // 👇 NEW ADDITIONS
    private Long organizationId;
    private String role;

    public EmployeeRequest() {}

    public EmployeeRequest(String email, String name, String password,
                           Long organizationId, String role) {
        this.email = email;
        this.name = name;
        this.password = password;
        this.organizationId = organizationId;
        this.role = role;
    }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    // 👇 NEW GETTER/SETTER
    public Long getOrganizationId() { return organizationId; }
    public void setOrganizationId(Long organizationId) { this.organizationId = organizationId; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
}