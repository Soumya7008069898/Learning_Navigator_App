package com.crio.learning_navigator.Service.Implementations;

import java.util.ArrayList;
import java.util.List;
import com.crio.learning_navigator.Entity.Subject;
import com.crio.learning_navigator.Exception.ResourceNotFoundException;
import com.crio.learning_navigator.Repository.SubjectRepository;
import com.crio.learning_navigator.Service.SubjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SubjectServiceImpl implements SubjectService {

    @Autowired
    private SubjectRepository subjectRepository;
    
    //service method for creation of subject
    @Override
    public Subject createSubject(String subjectName) {
        // TODO Auto-generated method stub
        Subject subject=new Subject();
        subject.setSubjectName(subjectName);
        subject.setStudents(new ArrayList<>());

        //save and return subject
        return subjectRepository.save(subject);
    }

    //service method to fetch subject by id
    @Override
    public Subject findBySubjectId(Long subjectId) {
        // TODO Auto-generated method stub
        Subject subject=subjectRepository.findById(subjectId).orElseThrow(()->new ResourceNotFoundException("Subject with id: "+subjectId+" not found"));
        return subject;
    }

    //service method to find all subject
    @Override
    public List<Subject> findAllSubject() {
        // TODO Auto-generated method stub
        return subjectRepository.findAll();
    }
    
}
