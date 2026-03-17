package com.bankingsystem.user_service.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "users")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String userId;

    private String name;

    private String email;

    private long phone;

    private String password;

    private String address;

    @Enumerated(EnumType.STRING)
    private Role role;  // ADMIN / CUSTOMER / EMPLOYEE / MANAGER

    private LocalDateTime createdAt;

    @PrePersist public void setCreatedAt() {
        this.createdAt = LocalDateTime.now();
    }

}
