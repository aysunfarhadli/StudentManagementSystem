package com.ltc.StudentManagementSystem.service;

import com.ltc.StudentManagementSystem.dto.request.StudentRequestDto;
import com.ltc.StudentManagementSystem.dto.response.StudentResponseDto;
import com.ltc.StudentManagementSystem.entity.Student;
import com.ltc.StudentManagementSystem.exception.NotFoundException;
import com.ltc.StudentManagementSystem.mapper.StudentMapper;
import com.ltc.StudentManagementSystem.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class StudentService {

    private final StudentRepository studentRepository;
    private final StudentMapper studentMapper;

    public StudentResponseDto create(StudentRequestDto dto) {
        Student saved = studentRepository.save(studentMapper.toEntity(dto));
        return studentMapper.toResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<StudentResponseDto> getAll() {
        return studentRepository.findAll().stream().map(studentMapper::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public StudentResponseDto getById(Long id) {
        return studentMapper.toResponse(find(id));
    }

    public StudentResponseDto update(Long id, StudentRequestDto dto) {
        Student s = find(id);
        studentMapper.update(s, dto);
        return studentMapper.toResponse(studentRepository.save(s));
    }

    public void delete(Long id) {
        if (!studentRepository.existsById(id)) {
            throw new NotFoundException("Student not found: " + id);
        }
        studentRepository.deleteById(id);
    }

    private Student find(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Student not found: " + id));
    }
}
