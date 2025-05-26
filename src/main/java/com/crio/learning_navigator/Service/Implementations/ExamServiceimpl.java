package com.crio.learning_navigator.Service.Implementations;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import com.crio.learning_navigator.Entity.Exam;
import com.crio.learning_navigator.Entity.Subject;
import com.crio.learning_navigator.Exception.ResourceNotFoundException;
import com.crio.learning_navigator.Repository.ExamRepository;
import com.crio.learning_navigator.Repository.SubjectRepository;
import com.crio.learning_navigator.Service.ExamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ExamServiceimpl implements ExamService {

    @Autowired
    private ExamRepository examRepository;

    @Autowired
    private SubjectRepository subjectRepository;

    @Override
    public Exam createExam(Long subjectId) {
        // TODO Auto-generated method stub
        Subject subject=subjectRepository.findById(subjectId).orElseThrow(()->new RuntimeException("Subject with id: "+subjectId+ " not found"));
        Exam exam=new Exam();
        exam.setSubject(subject);
        exam.setStudents(new ArrayList<>());
        return examRepository.save(exam);
    }

    @Override
    public Exam findExamById(Long examId) {
        // TODO Auto-generated method stub
        Exam exam=examRepository.findById(examId).orElseThrow(()-> new ResourceNotFoundException("Exam with id: "+ examId+" not found"));
        return exam;
    }

    @Override
    public List<Exam> findAllExams() {
        // TODO Auto-generated method stub
        return examRepository.findAll();
    }
    
}
