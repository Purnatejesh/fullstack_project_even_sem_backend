package com.edutrack.dto;

import com.edutrack.model.User;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor   // ✅ IMPORTANT FIX
public class AuthResponse {
    private String token;
    private String email;
    private String fullName;
    private User.Role role;
    private String message;
}