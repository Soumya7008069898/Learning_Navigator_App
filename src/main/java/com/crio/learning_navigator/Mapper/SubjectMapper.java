package com.crio.learning_navigator.Mapper;

import com.crio.learning_navigator.Dtos.SubjectResponseDto;
import com.crio.learning_navigator.Entity.Subject;

public class SubjectMapper {
    public static SubjectResponseDto convertToDto(Subject subject) {
        SubjectResponseDto dto = new SubjectResponseDto();
        dto.setId(subject.getSubjectId());
        dto.setSubjectName(subject.getSubjectName());
        return dto;
    }
}
