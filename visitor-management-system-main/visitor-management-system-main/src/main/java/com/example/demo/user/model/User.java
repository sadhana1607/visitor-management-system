package com.example.demo.user.model;

import com.example.demo.user.model.Role;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class User {

        @Id
        @GeneratedValue(strategy = GenerationType.AUTO)
        private Long id;

        private String email;
        private String password;

        @Enumerated(EnumType.STRING)
        private Role role;

    public User() {

    }
    public User( String username, String password, Role role) {

        this.email = username;
        this.password = password;
        this.role = role;
    }
}
