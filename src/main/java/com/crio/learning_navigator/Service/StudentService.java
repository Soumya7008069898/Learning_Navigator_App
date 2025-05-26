package com.crio.learning_navigator.Service;

import java.util.List;
import com.crio.learning_navigator.Entity.Student;

public interface StudentService {
    Student createStudent(String studentName);
    Student getStudentById(Long studentId);
    List<Student> getAllStudent();
    Student enrollSubject(Long studentId,Long subjectId);
    Student registerExam(Long studentId,Long examId);
}
