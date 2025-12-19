package com.docker.mapper;


import com.docker.dto.StudentRequestDto;
import com.docker.dto.StudentResponseDto;
import com.docker.model.Student;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface StudentMapper {

    // Converts RequestDto to Entity
    @Mapping(target = "id", ignore = true) // ID is auto-generated
    @Mapping(target = "isActive", constant = "true") // Default value
    Student toEntity(StudentRequestDto dto);

    // Converts Entity to ResponseDto
    StudentResponseDto toResponseDto(Student entity);
}