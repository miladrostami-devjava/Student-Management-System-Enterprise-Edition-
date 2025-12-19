package com.docker.service;

import com.docker.dto.StudentRequestDto;
import com.docker.dto.StudentResponseDto;


import java.util.List;

public interface StudentService {
    List<StudentResponseDto> getAllStudents();
    StudentResponseDto getStudentById(Long id);
    StudentResponseDto createStudent(StudentRequestDto studentDto);
    List<StudentResponseDto> createStudents(List<StudentRequestDto> studentDtos);
    StudentResponseDto updateStudent(Long id, StudentRequestDto studentDto);
    void deleteStudent(Long id);

    // 5 New Methods
    List<StudentResponseDto> getStudentsByMajorAndAge(String major, Integer minAge);
    List<StudentResponseDto> searchByEmailDomain(String domain);
    void deactivateStudents(List<Long> ids);
    long countTotalStudents();
    boolean isEmailTaken(String email);


}
