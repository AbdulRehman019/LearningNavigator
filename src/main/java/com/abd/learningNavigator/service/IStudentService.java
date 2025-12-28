package com.abd.learningNavigator.service;

import com.abd.learningNavigator.dto.StudentRequest;
import com.abd.learningNavigator.dto.StudentResponse;

public interface IStudentService {
    StudentResponse createStudent(StudentRequest request);
    StudentResponse updateStudent(Long studentId, StudentRequest request);
    StudentResponse getStudent(Long studentId);
    void deleteStudent(Long studentId);
    StudentResponse enrollStudentInSubject(Long studentId, Long subjectId);
}

