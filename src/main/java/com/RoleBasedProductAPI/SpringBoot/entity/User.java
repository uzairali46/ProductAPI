package com.RoleBasedProductAPI.SpringBoot.entity;


import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "user")
@Data

public class User {

    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private Long Id;

    @Column(nullable = false)
    private String userName;

    @Column(nullable = false)
    private String email;

    private String password;

    private String role;

}
