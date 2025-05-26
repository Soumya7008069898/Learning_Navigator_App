package com.crio.learning_navigator.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;
import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name="students")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long studentId;
    @NotBlank
    @Column(unique = true) 
    private String studentName;

    @ManyToMany
    @JoinTable(
        name="student_subject",
        joinColumns = @JoinColumn(name="studentId"),
        inverseJoinColumns = @JoinColumn(name="subjectId")
    )
    private List<Subject> subjects;

    @ManyToMany
    @JoinTable(
        name="student_exam",
        joinColumns=@JoinColumn(name="studentId"),
        inverseJoinColumns = @JoinColumn(name="examId")
    )
    private List<Exam> exams;
}
