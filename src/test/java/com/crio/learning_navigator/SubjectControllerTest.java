package com.crio.learning_navigator;

import com.crio.learning_navigator.Controller.SubjectController;
import com.crio.learning_navigator.Dtos.Request.CreateSubjectRequest;
import com.crio.learning_navigator.Entity.Subject;
import com.crio.learning_navigator.Service.SubjectService;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;

import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;

import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(SubjectController.class)
public class SubjectControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private SubjectService subjectService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    public void testCreateSubject_Success() throws Exception {
        // create mock
        CreateSubjectRequest request = new CreateSubjectRequest();
        request.setName("DSA");

        Subject subject = new Subject();
        subject.setSubjectId(1L);
        subject.setSubjectName("DSA");

        //mocking invocation
        Mockito.when(subjectService.createSubject(Mockito.anyString())).thenReturn(subject);

        //  Assertions
        mockMvc.perform(post("/subjects")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.subjectName").value("DSA"));
    }

    @Test
    public void testCreateSubject_BlankName_ShouldReturn400() throws Exception {
        // set new instance
        CreateSubjectRequest request = new CreateSubjectRequest();
        request.setName("");  // Blank name

        // Assertions
        mockMvc.perform(post("/subjects")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }
}
