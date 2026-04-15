package com.ltc.StudentManagementSystem.mapper;

import com.ltc.StudentManagementSystem.dto.response.EnrollmentResponseDto;
import com.ltc.StudentManagementSystem.entity.Course;
import com.ltc.StudentManagementSystem.entity.Enrollment;
import com.ltc.StudentManagementSystem.entity.Instructor;
import com.ltc.StudentManagementSystem.entity.Student;
import org.springframework.stereotype.Component;

@Component
public class EnrollmentMapper {

    public EnrollmentResponseDto toResponse(Enrollment e) {
        Student s = e.getStudent();
        Course c = e.getCourse();
        Instructor i = c == null ? null : c.getInstructor();
        return EnrollmentResponseDto.builder()
                .id(e.getId())
                .studentName(s == null ? null : s.getFirstName() + " " + s.getLastName())
                .courseName(c == null ? null : c.getCourseName())
                .instructorName(i == null ? null : i.getFirstName() + " " + i.getLastName())
                .enrolledAt(e.getEnrolledAt())
                .grade(e.getGrade())
                .build();
    }
}
