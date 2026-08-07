package com.examly.springapp.dto;

import com.examly.springapp.model.Role;
import lombok.*;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegisterRequest {

    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "Email is required")
    @javax.validation.constraints.Pattern(
            regexp = "^[a-z0-9+_.-]+@gmail\\.com$",
            message = "Invalid email format"
    )
    private String email;

    @NotBlank(message = "Password is required")
    @Size(min = 6, message = "Password must contain at least 6 characters")
    private String password;

    // Optional — defaults to ATTENDEE if not provided
    private Role role;
}
