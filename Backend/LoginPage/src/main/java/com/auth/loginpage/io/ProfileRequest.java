package com.auth.loginpage.io;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProfileRequest {

    @NotBlank(message = "Name cannot be empty")
    private String name;
    @Email(message = "Invalid email format")
    @NotNull(message = "Email should not be empty")
    private String email;
    @Size(min = 6, message = "Password length should be at least 6 characters")
    private String password;
}
