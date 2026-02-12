package com.company.repositories.interfaces;

import com.company.models.Subject;

import java.util.List;

public interface ISubjectRepository {
    boolean createSubject(Subject subjectToCreate);
    Subject getSubjectById(int subjectSearchIdentifier);
    List<Subject> getAllSubjects();
    boolean updateSubject(Subject subjectToUpdate);
    boolean deleteSubject(int subjectDeleteIdentifier);
}
