package com.abd.learningNavigator.service;

import com.abd.learningNavigator.dto.StudentRequest;
import com.abd.learningNavigator.dto.StudentResponse;
import com.abd.learningNavigator.dto.SubjectResponse;
import com.abd.learningNavigator.entity.Student;
import com.abd.learningNavigator.entity.Subject;
import com.abd.learningNavigator.exception.StudentAlreadyEnrolledException;
import com.abd.learningNavigator.exception.StudentNotFoundException;
import com.abd.learningNavigator.exception.SubjectNotFoundException;
import com.abd.learningNavigator.repository.StudentRepository;
import com.abd.learningNavigator.repository.SubjectRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.stream.Collectors;

@Service
public class StudentServiceImpl implements IStudentService {
    private StudentRepository studentRepository;
    private SubjectRepository subjectRepository;
    private ModelMapper modelMapper;

    public StudentServiceImpl(StudentRepository studentRepository, ModelMapper modelMapper,
                              SubjectRepository subjectRepository) {
        this.studentRepository = studentRepository;
        this.modelMapper = modelMapper;
        this.subjectRepository = subjectRepository;
    }

    @Override
    public StudentResponse createStudent(StudentRequest request) {
        Student student = modelMapper.map(request, Student.class);
        Student savedStudent = studentRepository.save(student);
        return modelMapper.map(savedStudent, StudentResponse.class);
    }

    @Override
    public StudentResponse updateStudent(Long studentId, StudentRequest request) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new StudentNotFoundException(studentId));

        student.setName(request.getName());
        Student updatedStudent = studentRepository.save(student);

        return modelMapper.map(updatedStudent, StudentResponse.class);
    }

    @Override
    public StudentResponse getStudent(Long studentId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new StudentNotFoundException(studentId));

        return modelMapper.map(student, StudentResponse.class);
    }

    @Override
    public void deleteStudent(Long studentId) {
        if (!studentRepository.existsById(studentId)) {
            throw new StudentNotFoundException(studentId);
        }
        studentRepository.deleteById(studentId);
    }

    @Override
    public StudentResponse enrollStudentInSubject(Long studentId, Long subjectId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new StudentNotFoundException(studentId));

        Subject subject = subjectRepository.findById(subjectId)
                .orElseThrow(() -> new SubjectNotFoundException(subjectId));

        if(student.getSubjects().contains(subject)) {
            throw new StudentAlreadyEnrolledException(studentId, subjectId);
        }

        student.getSubjects().add(subject);
        subject.getStudents().add(student);

        Student savedStudent = studentRepository.save(student);

        // studentResponse.getSubjects() is empty because savedStudent and StudentResponse fields do not match.
        StudentResponse studentResponse = modelMapper.map(savedStudent, StudentResponse.class);

        // Added Set<SubjectResponse> manually
        // Could have added it automatically using converter in modelmapper.
        Set<SubjectResponse> subjectResponses = savedStudent.getSubjects().stream()
                .map(s -> modelMapper.map(s, SubjectResponse.class))
                .collect(Collectors.toSet());
        studentResponse.setSubjects(subjectResponses);

        return studentResponse;
    }
}
