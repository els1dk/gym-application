package com.elsashyti.gym_app.DTO;

import com.elsashyti.gym_app.Enum.UserRole;

import java.time.LocalDateTime;

public class UsersDto {
    private Integer user_id;
    private String first_name;
    private String last_name;
    private String email;
    private String phone;
    private UserRole role;
    private String password_hash;
    private LocalDateTime created_at;

}
