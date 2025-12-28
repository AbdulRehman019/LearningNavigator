package com.abd.learningNavigator.service;

import com.abd.learningNavigator.dto.ExamRequest;
import com.abd.learningNavigator.dto.ExamResponse;

import java.util.List;

public interface IExamService {
    // Create a new exam
    ExamResponse createExam(ExamRequest examRequest);

    // Update an existing exam
    ExamResponse updateExam(Long examId, ExamRequest examRequest);

    // Delete an exam
    void deleteExam(Long examId);

    // Get an exam by ID
    ExamResponse getExamById(Long examId);

    // Get all exams
    List<ExamResponse> getAllExams();

    // Register a student for an exam
    ExamResponse registerStudentForExam(Long examId, Long studentId);
}
