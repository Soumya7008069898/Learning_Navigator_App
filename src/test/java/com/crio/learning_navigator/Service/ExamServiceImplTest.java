package com.crio.learning_navigator.Service;

import com.crio.learning_navigator.Entity.Exam;
import com.crio.learning_navigator.Entity.Subject;
import com.crio.learning_navigator.Exception.ResourceNotFoundException;
import com.crio.learning_navigator.Repository.ExamRepository;
import com.crio.learning_navigator.Repository.SubjectRepository;
import com.crio.learning_navigator.Service.Implementations.ExamServiceimpl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ExamServiceImplTest {
    
    @Mock
    private ExamRepository examRepository;

    @Mock
    private SubjectRepository subjectRepository;

    @InjectMocks
    private ExamServiceimpl examService;

    private Subject subject;
    private Exam exam;

    @BeforeEach
    void setUp() {
        subject = new Subject();
        subject.setSubjectId(1L);
        subject.setSubjectName("Science");
        subject.setStudents(new ArrayList<>());

        exam = new Exam();
        exam.setExamId(100L);
        exam.setSubject(subject);
        exam.setStudents(new ArrayList<>());
    }

    //test for creating exam successfully
    @Test
    void shouldCreateExamSuccessfully() {
        when(subjectRepository.findById(1L)).thenReturn(Optional.of(subject));
        when(examRepository.save(any(Exam.class))).thenReturn(exam);

        //invocation
        Exam result = examService.createExam(1L);

        //assertions
        assertNotNull(result);
        assertEquals(100L, result.getExamId());
        assertEquals(subject, result.getSubject());
        verify(subjectRepository).findById(1L);
        verify(examRepository).save(any(Exam.class));
    }

    // test for subject not found
    @Test
    void shouldThrowExceptionWhenSubjectNotFound() {
        when(subjectRepository.findById(2L)).thenReturn(Optional.empty());

        //assertions
        assertThrows(RuntimeException.class, () -> examService.createExam(2L));
        verify(subjectRepository).findById(2L);
    }

    //test for find exam by id
    @Test
    void shouldReturnExamById() {
        when(examRepository.findById(100L)).thenReturn(Optional.of(exam));

        Exam result = examService.findExamById(100L);

        //assertions
        assertEquals(100L, result.getExamId());
        assertEquals(subject, result.getSubject());
        verify(examRepository).findById(100L);
    }

    //test for exam not found
    @Test
    void shouldThrowExceptionWhenExamNotFound() {
        when(examRepository.findById(999L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> examService.findExamById(999L));
        verify(examRepository).findById(999L);
    }
}
