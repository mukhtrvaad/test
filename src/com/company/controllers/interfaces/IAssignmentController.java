package com.company.controllers.interfaces;

public interface IAssignmentController {
    String createAssignment(int assignmentId, int professorId, int subjectId, int trimester);
    String getAssignmentById(int assignmentId);
    String getAllAssignments();
    String deleteAssignment(int assignmentId);
}
