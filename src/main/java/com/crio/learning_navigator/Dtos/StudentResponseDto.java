package com.crio.learning_navigator.Dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentResponseDto {
    private Long id;
    private String name;
    private List<SubjectResponseDto> enrolledSubjects;
    private List<ExamResponseDto> enrolledExams;
}
