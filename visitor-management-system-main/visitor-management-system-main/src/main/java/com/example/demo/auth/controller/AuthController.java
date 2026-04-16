package com.example.demo.auth.controller;

import com.example.demo.auth.dto.AuthRequest;
import com.example.demo.auth.service.AuthService;
import com.example.demo.user.model.User;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    @Autowired
    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public String login(@RequestBody AuthRequest request, HttpSession session) {

        User user = authService.login(request);

        session.setAttribute("user", user);

        return "Login Successful: " + user.getRole();
    }

    // Logout endpoint (optional)
    @PostMapping("/logout")
    public String logout(HttpServletRequest request) {
        request.getSession().invalidate();
        return "Logout successful";
    }

    // Test endpoint for role-based access
    @GetMapping("/hello")
    public String hello() {
        return "Hello, you are logged in!";
    }
}

