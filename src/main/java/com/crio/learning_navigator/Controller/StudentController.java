package com.crio.learning_navigator.Controller;

import jakarta.validation.Valid;
import java.util.List;
import java.util.stream.Collectors;
import com.crio.learning_navigator.Dtos.StudentResponseDto;
import com.crio.learning_navigator.Dtos.Request.CreateStudentRequest;
import com.crio.learning_navigator.Entity.Student;
import com.crio.learning_navigator.Mapper.StudentMapper;
import com.crio.learning_navigator.Service.StudentService;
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
@RequestMapping("/students")
public class StudentController {
    
    @Autowired
    private StudentService studentService;

    //controller method for student creation
    @PostMapping
    public ResponseEntity<StudentResponseDto> postStudent(@Valid @RequestBody CreateStudentRequest request){
        Student savedStudent=studentService.createStudent(request.getName());
        StudentResponseDto response=StudentMapper.convertToDto(savedStudent);
        return new ResponseEntity<>(response,HttpStatus.CREATED);
    }

    //controller method for fetch all students
    @GetMapping
    public ResponseEntity<List<StudentResponseDto>> findAllStudents(){
        List<Student> savedStudents=studentService.getAllStudent();
        List<StudentResponseDto> responses=savedStudents.stream()
                                            .map(s->StudentMapper.convertToDto(s))
                                            .collect(Collectors.toList());
        return ResponseEntity.ok(responses);

    }

    //controller method for finding student by id
    @GetMapping("/{id}")
    public ResponseEntity<StudentResponseDto> findStudentById(@PathVariable("id") Long id){
        Student student=studentService.getStudentById(id);
        StudentResponseDto response=StudentMapper.convertToDto(student);
        return ResponseEntity.ok(response);
    }

    //controller method for enrolling in subject
    @PostMapping("/{studentId}/subjects/{subjectId}")
    public ResponseEntity<StudentResponseDto> enrollInSubject(@PathVariable("studentId") Long studentId,@PathVariable("subjectId") Long subjectId){
        Student student=studentService.enrollSubject(studentId, subjectId);
        StudentResponseDto response=StudentMapper.convertToDto(student);
        return ResponseEntity.ok(response);
    }

    //controller method for enrolling in exam
    @PostMapping("/{studentId}/exams/{examId}")
    public ResponseEntity<StudentResponseDto> enrollInExam(@PathVariable("studentId") Long studentId,@PathVariable("examId") Long examId){
        Student student=studentService.registerExam(studentId, examId);
        StudentResponseDto response=StudentMapper.convertToDto(student);
        return ResponseEntity.ok(response);
    }

}
