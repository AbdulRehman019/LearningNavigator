package com.abd.learningNavigator.controller;

import com.abd.learningNavigator.dto.ExamRequest;
import com.abd.learningNavigator.dto.ExamResponse;
import com.abd.learningNavigator.service.IExamService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/exams")
public class ExamController {

    private final IExamService examService;

    public ExamController(IExamService examService) {
        this.examService = examService;
    }

    @PostMapping
    public ResponseEntity<ExamResponse> createExam(
            @RequestBody @Validated ExamRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(examService.createExam(request));
    }

    @PutMapping("/{examId}")
    public ResponseEntity<ExamResponse> updateExam(
            @PathVariable Long examId,
            @RequestBody @Validated ExamRequest request) {
        return ResponseEntity.ok(examService.updateExam(examId, request));
    }

    @GetMapping("/{examId}")
    public ResponseEntity<ExamResponse> getExam(
            @PathVariable Long examId) {
        return ResponseEntity.ok(examService.getExamById(examId));
    }

    @GetMapping
    public ResponseEntity<List<ExamResponse>> getAllExams() {
        return ResponseEntity.ok(examService.getAllExams());
    }

    @DeleteMapping("/{examId}")
    public ResponseEntity<Void> deleteExam(@PathVariable Long examId) {
        examService.deleteExam(examId);
        return ResponseEntity.noContent().build();
    }

    // ✅ Register student for exam
    @PostMapping("/{examId}/students/{studentId}")
    public ResponseEntity<ExamResponse> registerStudentForExam(
            @PathVariable Long examId,
            @PathVariable Long studentId) {
        return ResponseEntity.ok(
                examService.registerStudentForExam(examId, studentId)
        );
    }
}

