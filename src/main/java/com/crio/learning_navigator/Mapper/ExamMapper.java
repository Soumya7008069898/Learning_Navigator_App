package com.crio.learning_navigator.Mapper;

import com.crio.learning_navigator.Dtos.ExamResponseDto;
import com.crio.learning_navigator.Entity.Exam;

public class ExamMapper {
    public static ExamResponseDto convertToDto(Exam exam) {
        ExamResponseDto dto = new ExamResponseDto();
        dto.setId(exam.getExamId());

        // Exam name format based on subject name
        String examName = exam.getSubject() != null ? exam.getSubject().getSubjectName() + " EXAM" : "EXAM";
        dto.setExamName(examName);

        return dto;
    }
}
