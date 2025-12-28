package com.abd.learningNavigator.service;

import com.abd.learningNavigator.dto.SubjectRequest;
import com.abd.learningNavigator.dto.SubjectResponse;

public interface ISubjectService {
    SubjectResponse createSubject(SubjectRequest request);
    SubjectResponse updateSubject(Long subjectId, SubjectRequest request);
    SubjectResponse getSubject(Long subjectId);
    void deleteSubject(Long subjectId);
}

