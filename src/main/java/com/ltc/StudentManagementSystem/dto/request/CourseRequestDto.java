package com.ltc.StudentManagementSystem.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CourseRequestDto {

    @NotBlank
    private String courseName;

    @NotBlank
    private String courseCode;

    @NotNull
    @Positive
    private Integer credits;

    @NotNull
    private Long instructorId;
}
