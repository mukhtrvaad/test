package com.company.models;

public class Professor {
    private int professorUniqueIdentifier;
    private String professorFamilyName;
    private String professorDepartmentAffiliation;

    public Professor() {
    }

    public Professor(String professorFamilyName, String professorDepartmentAffiliation) {
        this.professorFamilyName = professorFamilyName;
        this.professorDepartmentAffiliation = professorDepartmentAffiliation;
    }

    public Professor(int professorUniqueIdentifier, String professorFamilyName, String professorDepartmentAffiliation) {
        this.professorUniqueIdentifier = professorUniqueIdentifier;
        this.professorFamilyName = professorFamilyName;
        this.professorDepartmentAffiliation = professorDepartmentAffiliation;
    }

    public int getProfessorUniqueIdentifier() {
        return professorUniqueIdentifier;
    }

    public void setProfessorUniqueIdentifier(int professorUniqueIdentifier) {
        this.professorUniqueIdentifier = professorUniqueIdentifier;
    }

    public String getProfessorFamilyName() {
        return professorFamilyName;
    }

    public void setProfessorFamilyName(String professorFamilyName) {
        this.professorFamilyName = professorFamilyName;
    }

    public String getProfessorDepartmentAffiliation() {
        return professorDepartmentAffiliation;
    }

    public void setProfessorDepartmentAffiliation(String professorDepartmentAffiliation) {
        this.professorDepartmentAffiliation = professorDepartmentAffiliation;
    }

    @Override
    public String toString() {
        return "Professor [pid=" + professorUniqueIdentifier +
                ", lastname=" + professorFamilyName +
                ", department=" + professorDepartmentAffiliation + "]";
    }
}
