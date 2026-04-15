package com.ltc.StudentManagementSystem.service;

import com.ltc.StudentManagementSystem.dto.request.EnrollmentRequestDto;
import com.ltc.StudentManagementSystem.dto.response.EnrollmentResponseDto;
import com.ltc.StudentManagementSystem.entity.Course;
import com.ltc.StudentManagementSystem.entity.Enrollment;
import com.ltc.StudentManagementSystem.entity.Student;
import com.ltc.StudentManagementSystem.exception.NotFoundException;
import com.ltc.StudentManagementSystem.mapper.EnrollmentMapper;
import com.ltc.StudentManagementSystem.repository.CourseRepository;
import com.ltc.StudentManagementSystem.repository.EnrollmentRepository;
import com.ltc.StudentManagementSystem.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final EnrollmentMapper enrollmentMapper;

    public EnrollmentResponseDto create(EnrollmentRequestDto dto) {
        Student student = studentRepository.findById(dto.getStudentId())
                .orElseThrow(() -> new NotFoundException("Student not found: " + dto.getStudentId()));
        Course course = courseRepository.findById(dto.getCourseId())
                .orElseThrow(() -> new NotFoundException("Course not found: " + dto.getCourseId()));

        if (enrollmentRepository.existsByStudentIdAndCourseId(student.getId(), course.getId())) {
            throw new IllegalArgumentException("Student already enrolled in this course");
        }

        Enrollment enrollment = Enrollment.builder()
                .student(student)
                .course(course)
                .enrolledAt(LocalDateTime.now())
                .grade(dto.getGrade())
                .build();

        return enrollmentMapper.toResponse(enrollmentRepository.save(enrollment));
    }

    @Transactional(readOnly = true)
    public List<EnrollmentResponseDto> getAll() {
        return enrollmentRepository.findAll().stream().map(enrollmentMapper::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public EnrollmentResponseDto getById(Long id) {
        return enrollmentMapper.toResponse(find(id));
    }

    public EnrollmentResponseDto updateGrade(Long id, Double grade) {
        Enrollment e = find(id);
        e.setGrade(grade);
        return enrollmentMapper.toResponse(enrollmentRepository.save(e));
    }

    public void delete(Long id) {
        if (!enrollmentRepository.existsById(id)) {
            throw new NotFoundException("Enrollment not found: " + id);
        }
        enrollmentRepository.deleteById(id);
    }

    private Enrollment find(Long id) {
        return enrollmentRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Enrollment not found: " + id));
    }
}
