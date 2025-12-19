package com.docker.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "students") // Best practice: explicit table name
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Student {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    // Expanded fields
    @Column(name = "national_code", length = 10, unique = true)
    private String nationalCode;

    private Integer age;

    private String major;

    @Column(name = "is_active")
    private Boolean isActive = true;


}
