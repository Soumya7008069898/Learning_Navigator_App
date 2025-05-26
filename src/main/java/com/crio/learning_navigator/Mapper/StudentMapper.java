package com.crio.learning_navigator.Mapper;

import java.util.List;
import java.util.stream.Collectors;
import com.crio.learning_navigator.Dtos.ExamResponseDto;
import com.crio.learning_navigator.Dtos.StudentResponseDto;
import com.crio.learning_navigator.Dtos.SubjectResponseDto;
import com.crio.learning_navigator.Entity.Student;

public class StudentMapper {
    public static StudentResponseDto convertToDto(Student student){

        List<SubjectResponseDto> subjectDtos = student.getSubjects().stream()
            .map(SubjectMapper::convertToDto)
            .collect(Collectors.toList());

        List<ExamResponseDto> examDtos = student.getExams().stream()
            .map(ExamMapper::convertToDto)
            .collect(Collectors.toList());

        StudentResponseDto response=new StudentResponseDto();
        response.setName(student.getStudentName());
        response.setId(student.getStudentId());
        response.setEnrolledExams(examDtos);
        response.setEnrolledSubjects(subjectDtos);
        
        return response;
    }
}
