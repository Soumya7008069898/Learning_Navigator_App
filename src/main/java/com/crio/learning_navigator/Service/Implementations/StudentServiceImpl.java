package com.crio.learning_navigator.Service.Implementations;

import java.util.ArrayList;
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

    //service method to create student
    @Override
    public Student createStudent(String studentName) {
        // TODO Auto-generated method stub
        Student student=new Student();
        student.setStudentName(studentName);
        student.setExams(new ArrayList<>());
        student.setSubjects(new ArrayList<>());
        
        return studentRepository.save(student);
    }

    //service method for get student by id
    @Override
    public Student getStudentById(Long studentId) {
        // TODO Auto-generated method stub
        return studentRepository.findById(studentId).orElseThrow(()->new ResourceNotFoundException("Student with this id "+studentId+ " doesn't exist"));
    }

    //service method to fetch all students
    @Override
    public List<Student> getAllStudent() {
        // TODO Auto-generated method stub
        return studentRepository.findAll();
    }

    //service method for subject enrollment
    @Override
    public Student enrollSubject(Long studentId, Long subjectId) {
        // TODO Auto-generated method stub
        //get the student and subject from their ids
        Student student=getStudentById(studentId);
        Subject subject=subjectRepository.findById(subjectId).orElseThrow(()-> new ResourceNotFoundException("Subject with this id "+subjectId+" doesn't exist"));

        //checking for duplicate enrollemnt
        if (student.getSubjects().contains(subject)) {
            throw new DuplicateEnrollmentException("Student with id: " + studentId + " has already enrolled in subject");
        }

        //udating the subjects student enrolled with and saving and returning it.
        student.getSubjects().add(subject);

        return studentRepository.save(student);
    }

    @Override
    public Student registerExam(Long studentId, Long examId) {
        // TODO Auto-generated method stub
        //fetching the student and exam from there ids
        Student student=getStudentById(studentId);
        Exam exam=examRepository.findById(examId).orElseThrow(()-> new ResourceNotFoundException("Exam with this id "+examId+" doesn't exist"));
        
        //get the subject from the associated exam
        Subject subject=exam.getSubject();

        //check the obtained subject is present in enrolled subjects of student
        if(!student.getSubjects().contains(subject)){
            throw new RuntimeException("Student must enroll in the subject before registering for the exam.");
        }
        
        //duplicate enrollment checking for exam
        if (student.getExams().contains(exam)) {
            throw new DuplicateEnrollmentException(
                "Student with id: " + studentId + " has already enrolled for this particular exam with id: " + examId);
        }

        //updating the exam the student have and saving it.
        student.getExams().add(exam);

        return studentRepository.save(student);
    }
    
}
