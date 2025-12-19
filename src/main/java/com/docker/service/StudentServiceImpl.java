package com.docker.service;

import com.docker.dto.StudentRequestDto;
import com.docker.dto.StudentResponseDto;
import com.docker.exception.StudentNotFoundException;
import com.docker.mapper.StudentMapper;
import com.docker.model.Student;
import com.docker.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j // Lombok annotation for SLF4J
public class StudentServiceImpl implements StudentService {

    private final StudentRepository repository;
    private final StudentMapper mapper;

    @Override
    public List<StudentResponseDto> getAllStudents() {
        log.info("Fetching all students from database");
        return repository.findAll().stream()
                .map(mapper::toResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public StudentResponseDto getStudentById(Long id) {
        log.debug("Fetching student with ID: {}", id);
        Student student = repository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException("Student not found with id: " + id));
        return mapper.toResponseDto(student);
    }




    @Override
    @Transactional
    public StudentResponseDto createStudent(StudentRequestDto studentDto) {
        log.info("Creating new student with email: {}", studentDto.getEmail());
        if (repository.existsByEmail(studentDto.getEmail())) {
            throw new IllegalArgumentException("Email already exists");
        }
        Student student = mapper.toEntity(studentDto);
        Student savedStudent = repository.save(student);
        return mapper.toResponseDto(savedStudent);
    }

    @Override
    @Transactional
    public List<StudentResponseDto> createStudents(List<StudentRequestDto> studentDtos) {
        log.info("Batch creating {} students", studentDtos.size());
        List<Student> students = studentDtos.stream()
                .map(mapper::toEntity)
                .collect(Collectors.toList());
        return repository.saveAll(students).stream()
                .map(mapper::toResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public StudentResponseDto updateStudent(Long id, StudentRequestDto studentDto) {
        log.info("Updating student ID: {}", id);
        Student existing = repository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException("Student not found with id: " + id));

        // Manual update or use a partial update mapper
        existing.setName(studentDto.getName());
        existing.setEmail(studentDto.getEmail());
        existing.setAge(studentDto.getAge());
        existing.setMajor(studentDto.getMajor());
        existing.setNationalCode(studentDto.getNationalCode());

        return mapper.toResponseDto(repository.save(existing));
    }

    @Override
    public void deleteStudent(Long id) {
        log.warn("Deleting student ID: {}", id);
        if (!repository.existsById(id)) {
            throw new StudentNotFoundException("Student not found with id: " + id);
        }
        repository.deleteById(id);
    }



    @Override
    public List<StudentResponseDto> getStudentsByMajorAndAge(String major, Integer minAge) {
        log.info("Filtering students by major: {} and minAge: {}", major, minAge);
        return repository.findActiveStudentsByMajorAndAge(major, minAge).stream()
                .map(mapper::toResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<StudentResponseDto> searchByEmailDomain(String domain) {
        return repository.findStudentsByEmailDomain(domain).stream()
                .map(mapper::toResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public void deactivateStudents(List<Long> ids) {
        log.info("Deactivating students with IDs: {}", ids);
        repository.updateStudentStatusBatch(ids, false);
    }

    @Override
    public long countTotalStudents() {
        return repository.count();
    }

    @Override
    public boolean isEmailTaken(String email) {
        return repository.existsByEmail(email);
    }


}