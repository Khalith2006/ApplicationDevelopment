package com.examly.springapp.dto;

import com.examly.springapp.model.Role;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuthResponse {

    private String token;
    private String message;
    private Role role;
}
