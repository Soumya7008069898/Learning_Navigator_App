package com.crio.learning_navigator.Controller;

import java.util.List;
import java.util.stream.Collectors;
import com.crio.learning_navigator.Dtos.ExamResponseDto;

import com.crio.learning_navigator.Entity.Exam;
import com.crio.learning_navigator.Mapper.ExamMapper;
import com.crio.learning_navigator.Service.ExamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/exams")
public class ExamController {
    
    @Autowired
    private ExamService examService;

    //controller method for creating exam
    @PostMapping("/subjects/{subjectId}")
    public ResponseEntity<ExamResponseDto> createExam(@PathVariable Long subjectId){
        Exam exam=examService.createExam(subjectId);
        ExamResponseDto response=ExamMapper.convertToDto(exam);
        return new ResponseEntity<>(response,HttpStatus.CREATED);
    }

    //controller method for get exam by exam id
    @GetMapping("/{id}")
    public ResponseEntity<ExamResponseDto> getExamById(@PathVariable Long id){
        Exam exam=examService.findExamById(id);
        ExamResponseDto response=ExamMapper.convertToDto(exam);
        return ResponseEntity.ok(response);
    }

    //controller method for get all exam list
    @GetMapping
    public ResponseEntity<List<ExamResponseDto>> getAllExam(){
        List<Exam> exams=examService.findAllExams();
        List<ExamResponseDto> responses=exams.stream()
                                        .map(e -> ExamMapper.convertToDto(e))
                                        .collect(Collectors.toList());
        return ResponseEntity.ok(responses);                                   
    }

}
