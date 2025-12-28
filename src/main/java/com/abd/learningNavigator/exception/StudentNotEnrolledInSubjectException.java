package com.abd.learningNavigator.exception;

public class StudentNotEnrolledInSubjectException extends RuntimeException {
    public StudentNotEnrolledInSubjectException(Long studentId, Long subjectId) {
        super("Student with id: " + studentId + " is not enrolled in subject with id: " + subjectId);
    }
}
