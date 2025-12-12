package com.stemlink.skillmentor.dtos.student;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class StudentCreateRequestDTO {
    @NotBlank(message = "first name is required.")
    @Size(min = 2, max = 50, message = "first name must have 2 to 50 characters.")
    private String firstName;

    @NotBlank(message = "last name id required.")
    @Size(min = 2, max = 50, message = "last name must have 2 to 50 characters.")
    private String lastName;

    @NotBlank(message = "email is required.")
    @Email(message = "invalid email format")
    @Size(max = 100, message = "email must not exceed 100 characters.")
    private String email;

    @Pattern(regexp = "^[0-9]{9,10}$", message = "invalid mobile number.")
    private String phoneNumber;

    @NotBlank(message = "learning goals is required.")
    @Size(min = 10, max = 1000, message = "Learning goals must be between 10 and 1000 characters")
    private String learningGoals;
}
