package com.ltc.StudentManagementSystem.service;

import com.ltc.StudentManagementSystem.dto.request.InstructorRequestDto;
import com.ltc.StudentManagementSystem.dto.response.InstructorResponseDto;
import com.ltc.StudentManagementSystem.entity.Instructor;
import com.ltc.StudentManagementSystem.exception.NotFoundException;
import com.ltc.StudentManagementSystem.mapper.InstructorMapper;
import com.ltc.StudentManagementSystem.repository.InstructorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class InstructorService {

    private final InstructorRepository instructorRepository;
    private final InstructorMapper instructorMapper;

    public InstructorResponseDto create(InstructorRequestDto dto) {
        Instructor saved = instructorRepository.save(instructorMapper.toEntity(dto));
        return instructorMapper.toResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<InstructorResponseDto> getAll() {
        return instructorRepository.findAll().stream().map(instructorMapper::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public InstructorResponseDto getById(Long id) {
        return instructorMapper.toResponse(find(id));
    }

    public InstructorResponseDto update(Long id, InstructorRequestDto dto) {
        Instructor i = find(id);
        instructorMapper.update(i, dto);
        return instructorMapper.toResponse(instructorRepository.save(i));
    }

    public void delete(Long id) {
        if (!instructorRepository.existsById(id)) {
            throw new NotFoundException("Instructor not found: " + id);
        }
        instructorRepository.deleteById(id);
    }

    private Instructor find(Long id) {
        return instructorRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Instructor not found: " + id));
    }
}
