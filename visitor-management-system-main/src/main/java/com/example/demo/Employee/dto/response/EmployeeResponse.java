package com.example.demo.Employee.dto.response;

public class EmployeeResponse {

    private Long id;
    private String email;
    private String name;
    private String role;   // 👈 NEW ADDITION

    public EmployeeResponse() {}

    public EmployeeResponse(Long id, String email, String name, String role) {
        this.id = id;
        this.email = email;
        this.name = name;
        this.role = role;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    // 👇 NEW GETTER/SETTER
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
}