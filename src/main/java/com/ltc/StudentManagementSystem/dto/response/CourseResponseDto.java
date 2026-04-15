package com.ltc.StudentManagementSystem.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CourseResponseDto {
    private Long id;
    private String courseName;
    private String courseCode;
    private Integer credits;
    private String instructorName;
}
