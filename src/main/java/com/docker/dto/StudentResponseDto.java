package com.docker.dto;


import lombok.Data;

@Data
public class StudentResponseDto {
    private Long id;
    private String name;
    private String email;
    private String major;
    private Integer age;
    // We might exclude sensitive data like nationalCode here if needed
}