package com.example.demo.organization.model;

import com.example.demo.user.model.User;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Organization {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(unique = true)
    private String name;

    private String address;

    private String type;

    private String email;

    private String phone;

    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;


}