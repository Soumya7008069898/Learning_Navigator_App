package com.crio.learning_navigator.Service.Implementations;

import java.util.ArrayList;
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

    //service method for creating exam
    @Override
    public Exam createExam(Long subjectId) {
        // TODO Auto-generated method stub
        //fetching the subject of what exam will be created
        Subject subject=subjectRepository.findById(subjectId).orElseThrow(()->new RuntimeException("Subject with id: "+subjectId+ " not found"));
        //creating exam and setting the values
        Exam exam=new Exam();
        exam.setSubject(subject);
        exam.setStudents(new ArrayList<>());
        //save the exam
        return examRepository.save(exam);
    }

    //service method to get exam by examid
    @Override
    public Exam findExamById(Long examId) {
        // TODO Auto-generated method stub
        Exam exam=examRepository.findById(examId).orElseThrow(()-> new ResourceNotFoundException("Exam with id: "+ examId+" not found"));
        return exam;
    }

    //service method to fetch all exams
    @Override
    public List<Exam> findAllExams() {
        // TODO Auto-generated method stub
        return examRepository.findAll();
    }
    
}
