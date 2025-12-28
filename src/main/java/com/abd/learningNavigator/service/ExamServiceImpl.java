package com.abd.learningNavigator.service;

import com.abd.learningNavigator.dto.ExamRequest;
import com.abd.learningNavigator.dto.ExamResponse;
import com.abd.learningNavigator.entity.Exam;
import com.abd.learningNavigator.entity.Student;
import com.abd.learningNavigator.entity.Subject;
import com.abd.learningNavigator.exception.*;
import com.abd.learningNavigator.repository.ExamRepository;
import com.abd.learningNavigator.repository.StudentRepository;
import com.abd.learningNavigator.repository.SubjectRepository;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class ExamServiceImpl implements IExamService {
    private ExamRepository examRepository;
    private ModelMapper modelMapper;
    private SubjectRepository subjectRepository;
    private StudentRepository studentRepository;

    public ExamServiceImpl(ExamRepository examRepository, ModelMapper modelMapper,
                           SubjectRepository subjectRepository, StudentRepository studentRepository) {
        this.examRepository = examRepository;
        this.modelMapper = modelMapper;
        this.studentRepository = studentRepository;
        this.subjectRepository = subjectRepository;
    }

    @Override
    public ExamResponse createExam(ExamRequest examRequest) {
        // It implies one subject can have only one exam
//        boolean examExist = examRepository.existsBySubjectId(examRequest.getSubjectId());
//        if(examExist)
//            throw new ExamAlreadyExistsException(examRequest.getSubjectId());

        Subject subject = subjectRepository.findById(examRequest.getSubjectId())
                .orElseThrow(() -> new SubjectNotFoundException(examRequest.getSubjectId()));


        Exam exam = modelMapper.map(examRequest, Exam.class);
        exam.setSubject(subject);
        Exam savedExam = examRepository.save(exam);

        ExamResponse examResponse = modelMapper.map(savedExam, ExamResponse.class);
        examResponse.setSubjectId(subject.getId());

        return examResponse;
    }

    @Override
    public ExamResponse updateExam(Long examId, ExamRequest examRequest) {
        Exam exam = examRepository.findById(examId)
                .orElseThrow(() -> new ExamDoesNotExistException(examId));

        Subject subject = subjectRepository.findById(examRequest.getSubjectId())
                .orElseThrow(() -> new SubjectNotFoundException(examRequest.getSubjectId()));

        exam.setSubject(subject);

        Exam savedExam = examRepository.save(exam);
        ExamResponse examResponse = modelMapper.map(savedExam, ExamResponse.class);
        examResponse.setStudents(
                savedExam.getStudents()
                        .stream()
                        .map(Student::getId)
                        .collect(Collectors.toSet())
        );

        examResponse.setSubjectId(savedExam.getSubject().getId());

        return examResponse;
    }

    @Override
    public void deleteExam(Long examId) {
        Exam exam = examRepository.findById(examId)
                .orElseThrow(() -> new ExamDoesNotExistException(examId));

        examRepository.delete(exam);
    }

    @Override
    public ExamResponse getExamById(Long examId) {
        Exam exam = examRepository.findById(examId)
                .orElseThrow(() -> new ExamDoesNotExistException(examId));

        ExamResponse examResponse = modelMapper.map(exam, ExamResponse.class);
        examResponse.setSubjectId(exam.getSubject().getId());
        examResponse.setStudents(
                exam.getStudents()
                        .stream()
                        .map(Student::getId)
                        .collect(Collectors.toSet())
        );


        return examResponse;
    }

    @Override
    public List<ExamResponse> getAllExams() {
        List<Exam> exams = examRepository.findAll();

        return exams.stream()
                .map(exam -> {
                    ExamResponse examResponse = modelMapper.map(exam, ExamResponse.class);
                    examResponse.setSubjectId(exam.getSubject().getId());
                    examResponse.setStudents(
                            exam.getStudents()
                                    .stream()
                                    .map(Student::getId)
                                    .collect(Collectors.toSet())
                    );
                    return examResponse;
                })
                .toList();
    }

    @Override
    public ExamResponse registerStudentForExam(Long examId, Long studentId) {
        Exam exam = examRepository.findById(examId)
                .orElseThrow(() -> new ExamDoesNotExistException(examId));

        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new StudentNotFoundException(studentId));

        if(!student.getSubjects().contains(exam.getSubject()))
            throw new StudentNotEnrolledInSubjectException(studentId, exam.getSubject().getId());

        if(exam.getStudents().contains(student))
            throw new StudentAlreadyEnrolledException(studentId, examId);

        // Database only requires this because student is the owning side
        student.getExams().add(exam);
        // It is required at the memory level to be in sync
        exam.getStudents().add(student);

        // Since it is transactional and both the entites are changed.
        // Hibernate will automatically save student as well.
        // If it was not transactional
        Exam savedExam = examRepository.save(exam);

        ExamResponse examResponse = modelMapper.map(savedExam, ExamResponse.class);
        examResponse.setSubjectId(exam.getSubject().getId());
        examResponse.setStudents(
                savedExam.getStudents()
                        .stream()
                        .map(Student::getId)
                        .collect(Collectors.toSet())
        );

        return examResponse;
    }
}
