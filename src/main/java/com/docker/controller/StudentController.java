package com.docker.controller;

import com.docker.common.ApiResponse;
import com.docker.dto.StudentRequestDto;
import com.docker.dto.StudentResponseDto;
import com.docker.model.Student;
import com.docker.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v3/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @GetMapping("/get-all-students")
    public ResponseEntity<ApiResponse<List<StudentResponseDto>>> getAllStudents() {
        List<StudentResponseDto> students = studentService.getAllStudents();
        return ResponseEntity.ok(ApiResponse.success(students, "Students retrieved successfully"));
    }

    @GetMapping("/get-student-by-id/{id}")
    public ResponseEntity<ApiResponse<StudentResponseDto>> getStudentById(@PathVariable Long id) {
        StudentResponseDto student = studentService.getStudentById(id);
        return ResponseEntity.ok(ApiResponse.success(student, "Student found"));
    }

    @PostMapping("/create-student")
    public ResponseEntity<ApiResponse<StudentResponseDto>> createStudent(@Valid @RequestBody StudentRequestDto studentDto) {
        StudentResponseDto createdStudent = studentService.createStudent(studentDto);
        return new ResponseEntity<>(ApiResponse.success(createdStudent, "Student created successfully"), HttpStatus.CREATED);
    }

    @PostMapping("/create-students")
    public ResponseEntity<ApiResponse<List<StudentResponseDto>>> createStudents(@Valid @RequestBody List<StudentRequestDto> studentDtos) {
        List<StudentResponseDto> createdStudents = studentService.createStudents(studentDtos);
        return new ResponseEntity<>(ApiResponse.success(createdStudents, "Batch creation successful"), HttpStatus.CREATED);
    }

    @PutMapping("/update-student/{id}")
    public ResponseEntity<ApiResponse<StudentResponseDto>> updateStudent(@PathVariable Long id, @Valid @RequestBody StudentRequestDto studentDto) {
        StudentResponseDto updatedStudent = studentService.updateStudent(id, studentDto);
        return ResponseEntity.ok(ApiResponse.success(updatedStudent, "Student updated successfully"));
    }

    @DeleteMapping("/delete-student/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return ResponseEntity.ok(ApiResponse.success(null, "Student deleted successfully"));
    }

    // --- Endpoints for New Service Methods ---

    @GetMapping("/filter-students")
    public ResponseEntity<ApiResponse<List<StudentResponseDto>>> filterStudents(
            @RequestParam String major,
            @RequestParam(defaultValue = "18") Integer minAge) {
        return ResponseEntity.ok(ApiResponse.success(studentService.getStudentsByMajorAndAge(major, minAge), "Filter applied"));
    }

    @GetMapping("/search-by-domain")
    public ResponseEntity<ApiResponse<List<StudentResponseDto>>> searchByDomain(@RequestParam String domain) {
        return ResponseEntity.ok(ApiResponse.success(studentService.searchByEmailDomain(domain), "Search results"));
    }
}