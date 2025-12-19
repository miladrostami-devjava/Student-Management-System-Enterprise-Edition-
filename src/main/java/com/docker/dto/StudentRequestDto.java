package com.docker.dto;


import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class StudentRequestDto {
    @NotBlank(message = "Name is required")
    private String name;

    @Email(message = "Invalid email format")
    @NotBlank(message = "Email is required")
    private String email;

    @Size(min = 10, max = 10, message = "National code must be 10 digits")
    private String nationalCode;

    @Min(value = 18, message = "Age must be at least 18")
    private Integer age;

    private String major;
}