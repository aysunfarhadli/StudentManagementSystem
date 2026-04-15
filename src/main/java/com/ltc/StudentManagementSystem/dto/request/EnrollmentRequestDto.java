package com.ltc.StudentManagementSystem.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EnrollmentRequestDto {

    @NotNull
    private Long studentId;

    @NotNull
    private Long courseId;

    private Double grade;
}
