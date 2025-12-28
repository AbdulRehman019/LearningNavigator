package com.abd.learningNavigator.exception;

public class ExamAlreadyExistsException extends RuntimeException {
    public ExamAlreadyExistsException(Long subjectId) {
        super("Exam with subject id: " + subjectId + " already exists...");
    }
}
