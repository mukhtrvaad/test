package com.company.controllers.interfaces;

public interface ISubjectController {
    String createSubject(int subjectId, String title, int credits);
    String getSubjectById(int subjectId);
    String getAllSubjects();
    String updateSubject(int subjectId, String title, int credits);
    String deleteSubject(int subjectId);
}
