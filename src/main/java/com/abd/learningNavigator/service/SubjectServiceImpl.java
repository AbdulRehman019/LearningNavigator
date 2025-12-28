package com.abd.learningNavigator.service;

import com.abd.learningNavigator.dto.SubjectRequest;
import com.abd.learningNavigator.dto.SubjectResponse;
import com.abd.learningNavigator.entity.Subject;
import com.abd.learningNavigator.exception.SubjectNotFoundException;
import com.abd.learningNavigator.repository.SubjectRepository;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class SubjectServiceImpl implements ISubjectService {

    private final SubjectRepository subjectRepository;
    private final ModelMapper modelMapper;

    public SubjectServiceImpl(SubjectRepository subjectRepository,
                              ModelMapper modelMapper) {
        this.subjectRepository = subjectRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    public SubjectResponse createSubject(SubjectRequest request) {
        Subject subject = modelMapper.map(request, Subject.class);
        Subject saved = subjectRepository.save(subject);
        return modelMapper.map(saved, SubjectResponse.class);
    }

    @Override
    public SubjectResponse updateSubject(Long subjectId, SubjectRequest request) {
        Subject subject = subjectRepository.findById(subjectId)
                .orElseThrow(() -> new SubjectNotFoundException(subjectId));

        modelMapper.map(request, subject);
        Subject updated = subjectRepository.save(subject);

        return modelMapper.map(updated, SubjectResponse.class);
    }

    @Override
    @Transactional
    public SubjectResponse getSubject(Long subjectId) {
        Subject subject = subjectRepository.findById(subjectId)
                .orElseThrow(() -> new SubjectNotFoundException(subjectId));

        return modelMapper.map(subject, SubjectResponse.class);
    }

    @Override
    public void deleteSubject(Long subjectId) {
        if (!subjectRepository.existsById(subjectId)) {
            throw new SubjectNotFoundException(subjectId);
        }
        subjectRepository.deleteById(subjectId);
    }
}

