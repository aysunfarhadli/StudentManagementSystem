package com.ltc.StudentManagementSystem.repository;

import com.ltc.StudentManagementSystem.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    Optional<Student> findByEmail(String email);

    Optional<Student> findByStudentNumber(String studentNumber);

    @Query("SELECT s FROM Student s WHERE LOWER(s.lastName) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Student> searchByLastName(@Param("keyword") String keyword);

    @Query(value = "SELECT * FROM students WHERE enrollment_date >= :date", nativeQuery = true)
    List<Student> findEnrolledAfter(@Param("date") java.time.LocalDate date);
}
