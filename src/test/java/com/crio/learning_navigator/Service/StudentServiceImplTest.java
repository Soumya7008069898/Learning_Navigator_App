package com.crio.learning_navigator.Service

import com.crio.learning_navigator.Entity.Exam;
import com.crio.learning_navigator.Entity.Student;
import com.crio.learning_navigator.Entity.Subject;
import com.crio.learning_navigator.Exception.DuplicateEnrollmentException;
import com.crio.learning_navigator.Exception.ResourceNotFoundException;
import com.crio.learning_navigator.Repository.ExamRepository;
import com.crio.learning_navigator.Repository.StudentRepository;
import com.crio.learning_navigator.Repository.SubjectRepository;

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
public class StudentServiceImplTest {
    
    @InjectMocks
    private StudentServiceImpl studentService;

    @Mock
    private StudentRepository studentRepository;

    @Mock
    private SubjectRepository subjectRepository;

    @Mock
    private ExamRepository examRepository;

    private Student student;

    @BeforeEach
    void setup() {
        student = new Student();
        student.setStudentId(1L);
        student.setStudentName("Alice");
        student.setSubjects(new ArrayList<>());
        student.setExams(new ArrayList<>());
    }

    //test to create student successfully
    @Test
    void shouldCreateStudentSuccessfully() {
        // Mock repository save behavior to return the pre-set student from @BeforeEach
        when(studentRepository.save(any(Student.class))).thenReturn(student);

        // Call the service method
        Student result = studentService.createStudent("Alice");

        // Assertions
        assertNotNull(result);
        assertEquals("Alice", result.getStudentName());
        assertEquals(1L, result.getStudentId());

        // Verify interaction
        verify(studentRepository).save(any(Student.class));
    }

    //test for get student by id if exists
    @Test
    void shouldReturnStudentByIdIfExists() {
        // Mock repository save behavior to return the pre-set student from @BeforeEach
        when(studentRepository.findById(1L)).thenReturn(Optional.of(student));
        //method innvocation
        Student result = studentService.getStudentById(1L);
        //assertion
        assertEquals("Alice", result.getStudentName());
        verify(studentRepository).findById(1L);
    }

    //test for subject enrollment
    @Test
    void shouldEnrollStudentInSubjectIfNotAlreadyEnrolled() {
        //creating mock data of subject
        Subject subject = new Subject(1L, "Math", "Desc", new ArrayList<>());
        // Mock repository
        when(studentRepository.findById(1L)).thenReturn(Optional.of(student));
        when(subjectRepository.findById(1L)).thenReturn(Optional.of(subject));
        when(studentRepository.save(any(Student.class))).thenReturn(student);

        //method innvocation
        Student result = studentService.enrollSubject(1L, 1L);
        //assertions
        assertTrue(result.getSubjects().contains(subject));
        verify(studentRepository).save(student);
    }

    //test for enrollemnet of student for an exam
    @Test
    void shouldThrowIfExamSubjectNotEnrolled() {
        //mock data for subject and exam
        Subject subject = new Subject(1L, "Math", "Desc", new ArrayList<>());
        Exam exam = new Exam(1L, "Math Final", subject);
        // Mock repository
        when(studentRepository.findById(1L)).thenReturn(Optional.of(student));
        when(examRepository.findById(1L)).thenReturn(Optional.of(exam));

        //invocation and assertions
        RuntimeException ex = assertThrows(RuntimeException.class, () -> studentService.registerExam(1L, 1L));

        assertEquals("Student must enroll in the subject before registering for the exam.", ex.getMessage());
    }
}
