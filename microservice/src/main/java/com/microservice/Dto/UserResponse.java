package com.microservice.Dto;

import com.microservice.model.UserRole;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UserResponse {


    private String id;
    private String email;
    private String password;
    private String firstname;
    private String lastName;
    private UserRole role = UserRole.USER;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String name;

}
