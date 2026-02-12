package com.company.controllers;

import com.company.controllers.interfaces.IAssignmentController;
import com.company.models.Assignment;
import com.company.repositories.interfaces.IAssignmentRepository;

import java.util.List;

public class AssignmentController implements IAssignmentController {
    private final IAssignmentRepository assignmentDataRepository;

    public AssignmentController(IAssignmentRepository assignmentDataRepository) {
        this.assignmentDataRepository = assignmentDataRepository;
    }

    @Override
    public String createAssignment(int assignmentId, int professorId, int subjectId, int trimester) {
        final Assignment newAssignmentEntity = new Assignment(assignmentId, professorId, subjectId, trimester);
        final boolean wasCreatedSuccessfully = assignmentDataRepository.createAssignment(newAssignmentEntity);
        if (!wasCreatedSuccessfully) {
            return "Assignment could not be created.";
        }
        return "Assignment created successfully.";
    }

    @Override
    public String getAssignmentById(int assignmentId) {
        final Assignment locatedAssignmentEntity = assignmentDataRepository.getAssignmentById(assignmentId);
        if (locatedAssignmentEntity == null) {
            return "Assignment with that identifier was not found.";
        }
        return locatedAssignmentEntity.toString();
    }

    @Override
    public String getAllAssignments() {
        final List<Assignment> entireAssignmentList = assignmentDataRepository.getAllAssignments();
        if (entireAssignmentList.isEmpty()) {
            return "No assignments found in database.";
        }
        final StringBuilder assignmentListOutputBuilder = new StringBuilder();
        int currentDisplayIndex = 0;
        while (currentDisplayIndex < entireAssignmentList.size()) {
            assignmentListOutputBuilder.append(entireAssignmentList.get(currentDisplayIndex).toString());
            assignmentListOutputBuilder.append("\n");
            currentDisplayIndex++;
        }
        return assignmentListOutputBuilder.toString();
    }

    @Override
    public String deleteAssignment(int assignmentId) {
        final boolean wasDeletedSuccessfully = assignmentDataRepository.deleteAssignment(assignmentId);
        if (!wasDeletedSuccessfully) {
            return "Assignment could not be deleted.";
        }
        return "Assignment deleted successfully.";
    }
}
