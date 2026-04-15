package com.ltc.StudentManagementSystem.mapper;

import com.ltc.StudentManagementSystem.dto.request.StudentRequestDto;
import com.ltc.StudentManagementSystem.dto.response.StudentResponseDto;
import com.ltc.StudentManagementSystem.entity.Enrollment;
import com.ltc.StudentManagementSystem.entity.Student;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class StudentMapper {

    public Student toEntity(StudentRequestDto dto) {
        return Student.builder()
                .firstName(dto.getFirstName())
                .lastName(dto.getLastName())
                .email(dto.getEmail())
                .studentNumber(dto.getStudentNumber())
                .enrollmentDate(dto.getEnrollmentDate())
                .build();
    }

    public void update(Student student, StudentRequestDto dto) {
        student.setFirstName(dto.getFirstName());
        student.setLastName(dto.getLastName());
        student.setEmail(dto.getEmail());
        student.setStudentNumber(dto.getStudentNumber());
        student.setEnrollmentDate(dto.getEnrollmentDate());
    }

    public StudentResponseDto toResponse(Student s) {
        List<String> courses = s.getEnrollments() == null ? List.of() :
                s.getEnrollments().stream()
                        .map(Enrollment::getCourse)
                        .filter(c -> c != null)
                        .map(c -> c.getCourseName())
                        .toList();

        return StudentResponseDto.builder()
                .id(s.getId())
                .firstName(s.getFirstName())
                .lastName(s.getLastName())
                .email(s.getEmail())
                .studentNumber(s.getStudentNumber())
                .enrollmentDate(s.getEnrollmentDate())
                .courses(courses)
                .build();
    }
}
