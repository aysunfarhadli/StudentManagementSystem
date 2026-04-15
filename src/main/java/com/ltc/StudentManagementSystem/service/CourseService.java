package com.ltc.StudentManagementSystem.service;

import com.ltc.StudentManagementSystem.dto.request.CourseRequestDto;
import com.ltc.StudentManagementSystem.dto.response.CourseResponseDto;
import com.ltc.StudentManagementSystem.entity.Course;
import com.ltc.StudentManagementSystem.entity.Instructor;
import com.ltc.StudentManagementSystem.exception.NotFoundException;
import com.ltc.StudentManagementSystem.mapper.CourseMapper;
import com.ltc.StudentManagementSystem.repository.CourseRepository;
import com.ltc.StudentManagementSystem.repository.InstructorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class CourseService {

    private final CourseRepository courseRepository;
    private final InstructorRepository instructorRepository;
    private final CourseMapper courseMapper;

    public CourseResponseDto create(CourseRequestDto dto) {
        Instructor instructor = instructorRepository.findById(dto.getInstructorId())
                .orElseThrow(() -> new NotFoundException("Instructor not found: " + dto.getInstructorId()));

        Course course = Course.builder()
                .courseName(dto.getCourseName())
                .courseCode(dto.getCourseCode())
                .credits(dto.getCredits())
                .instructor(instructor)
                .build();

        return courseMapper.toResponse(courseRepository.save(course));
    }

    @Transactional(readOnly = true)
    public List<CourseResponseDto> getAll() {
        return courseRepository.findAll().stream().map(courseMapper::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public CourseResponseDto getById(Long id) {
        return courseMapper.toResponse(find(id));
    }

    public CourseResponseDto update(Long id, CourseRequestDto dto) {
        Course c = find(id);
        Instructor instructor = instructorRepository.findById(dto.getInstructorId())
                .orElseThrow(() -> new NotFoundException("Instructor not found: " + dto.getInstructorId()));
        c.setCourseName(dto.getCourseName());
        c.setCourseCode(dto.getCourseCode());
        c.setCredits(dto.getCredits());
        c.setInstructor(instructor);
        return courseMapper.toResponse(courseRepository.save(c));
    }

    public void delete(Long id) {
        if (!courseRepository.existsById(id)) {
            throw new NotFoundException("Course not found: " + id);
        }
        courseRepository.deleteById(id);
    }

    private Course find(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Course not found: " + id));
    }
}
