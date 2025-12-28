package com.abd.learningNavigator.controller;

import com.abd.learningNavigator.dto.StudentRequest;
import com.abd.learningNavigator.dto.StudentResponse;
import com.abd.learningNavigator.service.IStudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final IStudentService studentService;

    public StudentController(IStudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    public ResponseEntity<StudentResponse> createStudent(
            @RequestBody @Validated StudentRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(studentService.createStudent(request));
    }

    @PutMapping("/{studentId}")
    public ResponseEntity<StudentResponse> updateStudent(
            @PathVariable Long studentId,
            @RequestBody @Validated StudentRequest request) {
        return ResponseEntity.ok(studentService.updateStudent(studentId, request));
    }

    @GetMapping("/{studentId}")
    public ResponseEntity<StudentResponse> getStudent(
            @PathVariable Long studentId) {
        return ResponseEntity.ok(studentService.getStudent(studentId));
    }

    @DeleteMapping("/{studentId}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long studentId) {
        studentService.deleteStudent(studentId);
        return ResponseEntity.noContent().build();
    }

    // ✅ Enroll student in subject
    @PostMapping("/{studentId}/subjects/{subjectId}")
    public ResponseEntity<StudentResponse> enrollStudentInSubject(
            @PathVariable Long studentId,
            @PathVariable Long subjectId) {
        return ResponseEntity.ok(
                studentService.enrollStudentInSubject(studentId, subjectId)
        );
    }
}

