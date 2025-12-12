package com.stemlink.skillmentor.dtos.user;

import com.stemlink.skillmentor.entities.UserType;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class UserCreateRequestDTO {
    @NotBlank(message = "First name is required")
    @Size(min = 2, max = 50, message = "First name must be between 2 and 50 characters")
    private String firstName;

    @NotBlank(message = "Last name is required")
    @Size(min = 2, max = 50, message = "Last name must be between 2 and 50 characters")
    private String lastName;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    @Size(max = 100, message = "Email must not exceed 100 characters")
    private String email;

    @NotBlank(message = "phone number is required.")
    @Pattern(regexp = "^[0-9]{9,10}$", message = "Phone number must be 9-10 digits")
    private String phoneNumber;

    @NotNull(message = "User type is required")
    private UserType userType;
}
