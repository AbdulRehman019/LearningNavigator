package com.abd.learningNavigator.repository;

import com.abd.learningNavigator.entity.Subject;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SubjectRepository extends JpaRepository<Subject, Long> {
}
