package com.crio.learning_navigator.Service.Implementations;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import com.crio.learning_navigator.Entity.Exam;
import com.crio.learning_navigator.Entity.Student;
import com.crio.learning_navigator.Entity.Subject;
import com.crio.learning_navigator.Exception.DuplicateEnrollmentException;
import com.crio.learning_navigator.Exception.ResourceNotFoundException;
import com.crio.learning_navigator.Repository.ExamRepository;
import com.crio.learning_navigator.Repository.StudentRepository;
import com.crio.learning_navigator.Repository.SubjectRepository;
import com.crio.learning_navigator.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentServiceImpl implements StudentService{

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private SubjectRepository subjectRepository;
    
    @Autowired
    private ExamRepository examRepository;

    @Override
    public Student createStudent(String studentName) {
        // TODO Auto-generated method stub
        Student student=new Student();
        student.setStudentName(studentName);
        student.setExams(new ArrayList<>());
        student.setSubjects(new ArrayList<>());
        
        return studentRepository.save(student);
    }

    @Override
    public Student getStudentById(Long studentId) {
        // TODO Auto-generated method stub
        return studentRepository.findById(studentId).orElseThrow(()->new ResourceNotFoundException("Student with this id "+studentId+ " doesn't exist"));
    }

    @Override
    public List<Student> getAllStudent() {
        // TODO Auto-generated method stub
        return studentRepository.findAll();
    }

    @Override
    public Student enrollSubject(Long studentId, Long subjectId) {
        // TODO Auto-generated method stub
        Student student=getStudentById(studentId);
        Subject subject=subjectRepository.findById(subjectId).orElseThrow(()-> new ResourceNotFoundException("Subject with this id "+subjectId+" doesn't exist"));

        if (student.getSubjects().contains(subject)) {
            throw new DuplicateEnrollmentException("Student with id: " + studentId + " has already enrolled in subject");
        }

        student.getSubjects().add(subject);

        //check later
        // subject.getStudents().add(student);
        // subjectRepository.save(subject);
        return studentRepository.save(student);
    }

    @Override
    public Student registerExam(Long studentId, Long examId) {
        // TODO Auto-generated method stub
        Student student=getStudentById(studentId);
        Exam exam=examRepository.findById(examId).orElseThrow(()-> new RuntimeException("Exam with this id "+examId+" doesn't exist"));
        
        Subject subject=exam.getSubject();

        if(!student.getSubjects().contains(subject)){
            throw new RuntimeException("Student must enroll in the subject before registering for the exam.");
        }
        
        //duplicate enrollment
        if (student.getExams().contains(exam)) {
            throw new DuplicateEnrollmentException(
                "Student with id: " + studentId + " has already enrolled for this particular exam with id: " + examId);
        }

        student.getExams().add(exam);

        //check later
        // exam.getStudents().add(student);
        // examRepository.save(exam);

        return studentRepository.save(student);
    }
    
}
