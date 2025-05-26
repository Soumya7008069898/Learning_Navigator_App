package com.crio.learning_navigator.Service;

import java.util.List;
import com.crio.learning_navigator.Entity.Exam;

public interface ExamService {
    Exam createExam(Long subjectId);
    Exam findExamById(Long examId);
    List<Exam> findAllExams();
}
