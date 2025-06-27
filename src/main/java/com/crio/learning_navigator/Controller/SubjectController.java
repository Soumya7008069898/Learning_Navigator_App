package com.crio.learning_navigator.Controller;

import jakarta.validation.Valid;
import java.util.List;
import java.util.stream.Collectors;
import com.crio.learning_navigator.Dtos.SubjectResponseDto;
import com.crio.learning_navigator.Dtos.Request.CreateSubjectRequest;
import com.crio.learning_navigator.Entity.Subject;
import com.crio.learning_navigator.Mapper.SubjectMapper;
import com.crio.learning_navigator.Service.SubjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/subjects")
public class SubjectController {
    @Autowired
    private SubjectService subjectService;

    //controller method for creating subject
    @PostMapping
    public ResponseEntity<SubjectResponseDto> createSubject(@Valid @RequestBody CreateSubjectRequest request){
        Subject subject=subjectService.createSubject(request.getName());
        SubjectResponseDto response=SubjectMapper.convertToDto(subject);
        return new ResponseEntity<>(response,HttpStatus.CREATED);
    }

    //controller method for get subject by subject id
    @GetMapping("/{id}")
    public ResponseEntity<SubjectResponseDto> getSubjectById(@PathVariable Long id){
        Subject subject=subjectService.findBySubjectId(id);
        SubjectResponseDto response=SubjectMapper.convertToDto(subject);
        return ResponseEntity.ok(response);
    }

    //controller method for getting all subject list
    @GetMapping
    public ResponseEntity<List<SubjectResponseDto>> getAllSubjects(){
        List<Subject> subjects=subjectService.findAllSubject();
        List<SubjectResponseDto> responses=subjects.stream()
                                            .map(s -> SubjectMapper.convertToDto(s))
                                            .collect(Collectors.toList());
        return ResponseEntity.ok(responses);
    }

}
