package com.abd.learningNavigator.exception;

public class ExamDoesNotExistException extends RuntimeException {
    public ExamDoesNotExistException(Long examId) {
        super("Exam with id: " + examId + " does not exist");
    }
}
