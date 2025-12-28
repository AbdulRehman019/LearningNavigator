package com.abd.learningNavigator.repository;

import com.abd.learningNavigator.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
