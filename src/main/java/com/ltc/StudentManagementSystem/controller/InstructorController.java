package com.ltc.StudentManagementSystem.controller;

import com.ltc.StudentManagementSystem.dto.request.InstructorRequestDto;
import com.ltc.StudentManagementSystem.dto.response.InstructorResponseDto;
import com.ltc.StudentManagementSystem.service.InstructorService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/instructors")
@RequiredArgsConstructor
@Tag(name = "Instructors", description = "Müəllim CRUD əməliyyatları")
@CrossOrigin
public class InstructorController {

    private final InstructorService instructorService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public InstructorResponseDto create(@Valid @RequestBody InstructorRequestDto dto) {
        return instructorService.create(dto);
    }

    @GetMapping
    public List<InstructorResponseDto> getAll() {
        return instructorService.getAll();
    }

    @GetMapping("/{id}")
    public InstructorResponseDto getById(@PathVariable Long id) {
        return instructorService.getById(id);
    }

    @PutMapping("/{id}")
    public InstructorResponseDto update(@PathVariable Long id, @Valid @RequestBody InstructorRequestDto dto) {
        return instructorService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        instructorService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
