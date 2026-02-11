package com.company.models;

public class Assignment {
    private int assignmentUniqueIdentifier;
    private int assignedProfessorIdentifier;
    private int assignedSubjectIdentifier;
    private int assignmentTrimesterValue;

    public Assignment() {
    }

    public Assignment(int assignedProfessorIdentifier, int assignedSubjectIdentifier, int assignmentTrimesterValue) {
        this.assignedProfessorIdentifier = assignedProfessorIdentifier;
        this.assignedSubjectIdentifier = assignedSubjectIdentifier;
        this.assignmentTrimesterValue = assignmentTrimesterValue;
    }

    public Assignment(int assignmentUniqueIdentifier, int assignedProfessorIdentifier,
                      int assignedSubjectIdentifier, int assignmentTrimesterValue) {
        this.assignmentUniqueIdentifier = assignmentUniqueIdentifier;
        this.assignedProfessorIdentifier = assignedProfessorIdentifier;
        this.assignedSubjectIdentifier = assignedSubjectIdentifier;
        this.assignmentTrimesterValue = assignmentTrimesterValue;
    }

    public int getAssignmentUniqueIdentifier() {
        return assignmentUniqueIdentifier;
    }

    public void setAssignmentUniqueIdentifier(int assignmentUniqueIdentifier) {
        this.assignmentUniqueIdentifier = assignmentUniqueIdentifier;
    }

    public int getAssignedProfessorIdentifier() {
        return assignedProfessorIdentifier;
    }

    public void setAssignedProfessorIdentifier(int assignedProfessorIdentifier) {
        this.assignedProfessorIdentifier = assignedProfessorIdentifier;
    }

    public int getAssignedSubjectIdentifier() {
        return assignedSubjectIdentifier;
    }

    public void setAssignedSubjectIdentifier(int assignedSubjectIdentifier) {
        this.assignedSubjectIdentifier = assignedSubjectIdentifier;
    }

    public int getAssignmentTrimesterValue() {
        return assignmentTrimesterValue;
    }

    public void setAssignmentTrimesterValue(int assignmentTrimesterValue) {
        this.assignmentTrimesterValue = assignmentTrimesterValue;
    }

    @Override
    public String toString() {
        return "Assignment [aid=" + assignmentUniqueIdentifier +
                ", pid=" + assignedProfessorIdentifier +
                ", sid=" + assignedSubjectIdentifier +
                ", trimester=" + assignmentTrimesterValue + "]";
    }
}
