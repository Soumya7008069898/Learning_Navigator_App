package com.crio.learning_navigator.Service;

import com.crio.learning_navigator.Entity.Subject;
import com.crio.learning_navigator.Exception.ResourceNotFoundException;
import com.crio.learning_navigator.Repository.SubjectRepository;
import com.crio.learning_navigator.Service.Implementations.SubjectServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.*;

@ExtendWith(MockitoExtension.class)
public class SubjectServiceImplTest {

    @Mock
    private SubjectRepository subjectRepository;

    @InjectMocks
    private SubjectServiceImpl subjectService;

    private Subject subject;

    @BeforeEach
    void setUp() {
        subject = new Subject();
        subject.setSubjectId(1L);
        subject.setSubjectName("Mathematics");
        subject.setStudents(new ArrayList<>());
    }
    //test for subject creation
    @Test
    void shouldCreateSubjectSuccessfully() {
        when(subjectRepository.save(any(Subject.class))).thenReturn(subject);
        //method innvocation
        Subject result = subjectService.createSubject("Mathematics");
        //assertions
        assertNotNull(result);
        assertEquals("Mathematics", result.getSubjectName());
        verify(subjectRepository).save(any(Subject.class));
    }

    //test for findbysubjectid
    @Test
    void shouldReturnSubjectById_WhenExists() {
        when(subjectRepository.findById(1L)).thenReturn(Optional.of(subject));

        Subject found = subjectService.findBySubjectId(1L);

        assertEquals("Mathematics", found.getSubjectName());
        assertEquals(1L, found.getSubjectId());
        verify(subjectRepository).findById(1L);
    }

    //test for subject not found
    @Test
    void shouldThrowException_WhenSubjectNotFound() {
        when(subjectRepository.findById(2L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> subjectService.findBySubjectId(2L));
        verify(subjectRepository).findById(2L);
    }

    //test for returning list of subject
    @Test
    void shouldReturnAllSubjects() {
        List<Subject> mockList = List.of(subject);
        when(subjectRepository.findAll()).thenReturn(mockList);

        List<Subject> result = subjectService.findAllSubject();

        assertEquals(1, result.size());
        assertEquals("Mathematics", result.get(0).getSubjectName());
        verify(subjectRepository).findAll();
    }
}
