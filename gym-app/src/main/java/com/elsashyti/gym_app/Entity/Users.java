package com.elsashyti.gym_app.Entity;

import com.elsashyti.gym_app.Enum.UserRole;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Entity
@Table(name = "users")
public class Users {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id",unique = true,nullable = false)
    private Integer user_id;

    @Column(name = "first_name",nullable = true)
    private String first_name;

    @Column(name = "last_name",nullable = true)
    private String last_name;

    @Column(name = "email",nullable = true)
    private String email;

    @Column(name = "phone",nullable = true)
    private String phone;

    @Enumerated(EnumType.STRING)
    @Column(name = "role",nullable = true)
    private UserRole role;

    @Column(name = "password_hash",nullable = true)
    private String password_hash;

    @Column(name = "created_at",nullable = true)
    private LocalDateTime created_at;





}
