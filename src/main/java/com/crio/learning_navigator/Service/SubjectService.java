package com.crio.learning_navigator.Service;

import java.util.List;
import com.crio.learning_navigator.Entity.Subject;

public interface SubjectService {
    Subject createSubject(String subjectName);
    Subject findBySubjectId(Long subjectId);
    List<Subject> findAllSubject();
}
