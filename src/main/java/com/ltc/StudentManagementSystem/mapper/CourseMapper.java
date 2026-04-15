package com.ltc.StudentManagementSystem.mapper;

import com.ltc.StudentManagementSystem.dto.response.CourseResponseDto;
import com.ltc.StudentManagementSystem.entity.Course;
import com.ltc.StudentManagementSystem.entity.Instructor;
import org.springframework.stereotype.Component;

@Component
public class CourseMapper {

    public CourseResponseDto toResponse(Course c) {
        Instructor i = c.getInstructor();
        String name = i == null ? null : i.getFirstName() + " " + i.getLastName();
        return CourseResponseDto.builder()
                .id(c.getId())
                .courseName(c.getCourseName())
                .courseCode(c.getCourseCode())
                .credits(c.getCredits())
                .instructorName(name)
                .build();
    }
}
