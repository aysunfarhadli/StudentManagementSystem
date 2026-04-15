package com.ltc.StudentManagementSystem.mapper;

import com.ltc.StudentManagementSystem.dto.request.InstructorRequestDto;
import com.ltc.StudentManagementSystem.dto.response.InstructorResponseDto;
import com.ltc.StudentManagementSystem.entity.Course;
import com.ltc.StudentManagementSystem.entity.Instructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class InstructorMapper {

    public Instructor toEntity(InstructorRequestDto dto) {
        return Instructor.builder()
                .firstName(dto.getFirstName())
                .lastName(dto.getLastName())
                .email(dto.getEmail())
                .department(dto.getDepartment())
                .build();
    }

    public void update(Instructor i, InstructorRequestDto dto) {
        i.setFirstName(dto.getFirstName());
        i.setLastName(dto.getLastName());
        i.setEmail(dto.getEmail());
        i.setDepartment(dto.getDepartment());
    }

    public InstructorResponseDto toResponse(Instructor i) {
        List<String> courses = i.getCourses() == null ? List.of() :
                i.getCourses().stream().map(Course::getCourseName).toList();
        return InstructorResponseDto.builder()
                .id(i.getId())
                .firstName(i.getFirstName())
                .lastName(i.getLastName())
                .email(i.getEmail())
                .department(i.getDepartment())
                .courses(courses)
                .build();
    }
}
