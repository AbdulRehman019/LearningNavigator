package com.abd.learningNavigator.exception;

public class StudentAlreadyEnrolledException extends RuntimeException {
    public StudentAlreadyEnrolledException(Long studentId, Long subjectId) {
        super("Student with id: " + studentId + " already enrolled in subject with id: " + subjectId);
    }
}
