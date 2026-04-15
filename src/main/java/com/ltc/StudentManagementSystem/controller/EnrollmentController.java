package com.ltc.StudentManagementSystem.controller;

import com.ltc.StudentManagementSystem.dto.request.EnrollmentRequestDto;
import com.ltc.StudentManagementSystem.dto.response.EnrollmentResponseDto;
import com.ltc.StudentManagementSystem.service.EnrollmentService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/enrollments")
@RequiredArgsConstructor
@Tag(name = "Enrollments", description = "Tələbə-Kurs qeydiyyatı")
@CrossOrigin
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EnrollmentResponseDto create(@Valid @RequestBody EnrollmentRequestDto dto) {
        return enrollmentService.create(dto);
    }

    @GetMapping
    public List<EnrollmentResponseDto> getAll() {
        return enrollmentService.getAll();
    }

    @GetMapping("/{id}")
    public EnrollmentResponseDto getById(@PathVariable Long id) {
        return enrollmentService.getById(id);
    }

    @PatchMapping("/{id}/grade")
    public EnrollmentResponseDto updateGrade(@PathVariable Long id, @RequestParam Double grade) {
        return enrollmentService.updateGrade(id, grade);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        enrollmentService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
