package com.ltc.StudentManagementSystem.dto.response;

import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InstructorResponseDto {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String department;
    private List<String> courses;
}
