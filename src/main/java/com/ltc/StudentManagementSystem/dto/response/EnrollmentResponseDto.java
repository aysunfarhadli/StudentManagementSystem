package com.ltc.StudentManagementSystem.dto.response;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EnrollmentResponseDto {
    private Long id;
    private String studentName;
    private String courseName;
    private String instructorName;
    private LocalDateTime enrolledAt;
    private Double grade;
}
