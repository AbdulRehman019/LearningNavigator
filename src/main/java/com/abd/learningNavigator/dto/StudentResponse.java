package com.abd.learningNavigator.dto;

import lombok.Data;

import java.util.Set;

@Data
public class StudentResponse {
    private Long id;
    private String name;
    Set<SubjectResponse> subjects;
}
