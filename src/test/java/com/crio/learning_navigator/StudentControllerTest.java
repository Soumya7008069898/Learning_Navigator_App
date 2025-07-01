package com.crio.learning_navigator;

import com.crio.learning_navigator.Entity.Student;
import com.crio.learning_navigator.Exception.GlobalExceptionHandler;
import com.crio.learning_navigator.Exception.ResourceNotFoundException;
import com.crio.learning_navigator.Service.StudentService;
import com.crio.learning_navigator.Mapper.StudentMapper;
import com.crio.learning_navigator.Controller.StudentController;
import com.crio.learning_navigator.Dtos.StudentResponseDto;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.util.List;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;

@ExtendWith(MockitoExtension.class)
public class StudentControllerTest {

    private MockMvc mockMvc;

    @Mock
    private StudentService studentService;

    @InjectMocks
    private StudentController studentController;

    @BeforeEach
    void setup() {
        mockMvc = MockMvcBuilders.standaloneSetup(studentController)
                  .setControllerAdvice(new GlobalExceptionHandler()) 
                  .build();
    }

    @Test
    void testGetAllStudents_returnsStudentList() throws Exception {
        //setting up the student data
        Student student = new Student();
        student.setStudentId(1L);
        student.setStudentName("Akash");
        student.setSubjects(List.of());
        student.setExams(List.of());

        //invocation and return
        when(studentService.getAllStudent()).thenReturn(List.of(student));

        //assertions
        mockMvc.perform(get("/students"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$[0].id").value(1))
            .andExpect(jsonPath("$[0].name").value("Akash"));
    }

    @Test
    void testGetStudentById_notFound() throws Exception {
        Long id = 42L;

        //invocation and return
        when(studentService.getStudentById(id))
            .thenThrow(new ResourceNotFoundException("Student not found"));

        //assertions
        mockMvc.perform(get("/students/" + id))
            .andExpect(status().isNotFound())
            .andExpect(jsonPath("$.error").value("Student not found"));
    }

    @Test
    void testEnrollStudentToSubject_success() throws Exception {
        Long studentId = 1L;
        Long subjectId = 2L;
        //seting up the student data
        Student updatedStudent = new Student();
        updatedStudent.setStudentId(studentId);
        updatedStudent.setStudentName("Akash");
        updatedStudent.setSubjects(List.of()); 
        updatedStudent.setExams(List.of());
        
        //invocation and return
        when(studentService.enrollSubject(studentId, subjectId)).thenReturn(updatedStudent);
        //mapper logic
        StudentResponseDto responseDto = StudentMapper.convertToDto(updatedStudent);

        //assertions
        mockMvc.perform(post("/students/{studentId}/subjects/{subjectId}", studentId, subjectId))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id").value(studentId))
            .andExpect(jsonPath("$.name").value("Akash"));
    }
}

