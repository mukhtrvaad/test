package com.company.models;

public class Subject {
    private int subjectUniqueIdentifier;
    private String subjectFullTitle;
    private int subjectCreditHours;

    public Subject() {
    }

    public Subject(String subjectFullTitle, int subjectCreditHours) {
        this.subjectFullTitle = subjectFullTitle;
        this.subjectCreditHours = subjectCreditHours;
    }

    public Subject(int subjectUniqueIdentifier, String subjectFullTitle, int subjectCreditHours) {
        this.subjectUniqueIdentifier = subjectUniqueIdentifier;
        this.subjectFullTitle = subjectFullTitle;
        this.subjectCreditHours = subjectCreditHours;
    }

    public int getSubjectUniqueIdentifier() {
        return subjectUniqueIdentifier;
    }

    public void setSubjectUniqueIdentifier(int subjectUniqueIdentifier) {
        this.subjectUniqueIdentifier = subjectUniqueIdentifier;
    }

    public String getSubjectFullTitle() {
        return subjectFullTitle;
    }

    public void setSubjectFullTitle(String subjectFullTitle) {
        this.subjectFullTitle = subjectFullTitle;
    }

    public int getSubjectCreditHours() {
        return subjectCreditHours;
    }

    public void setSubjectCreditHours(int subjectCreditHours) {
        this.subjectCreditHours = subjectCreditHours;
    }

    @Override
    public String toString() {
        return "Subject [sid=" + subjectUniqueIdentifier +
                ", title=" + subjectFullTitle +
                ", credits=" + subjectCreditHours + "]";
    }
}
