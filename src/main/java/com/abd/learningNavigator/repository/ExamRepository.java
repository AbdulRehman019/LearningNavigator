package com.abd.learningNavigator.repository;

import com.abd.learningNavigator.entity.Exam;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ExamRepository extends JpaRepository<Exam, Long> {
    Optional<Exam> findBySubjectId(Long subjectId);
    boolean existsBySubjectId(Long subjectId);
}
