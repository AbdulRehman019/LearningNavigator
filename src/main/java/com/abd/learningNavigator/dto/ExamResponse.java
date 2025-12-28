package com.abd.learningNavigator.dto;

import lombok.Data;

import java.util.Set;

@Data
public class ExamResponse {
    private Long id;
    private Long subjectId;
    private Set<Long> students;
}
