package com.company.controllers;

import com.company.controllers.interfaces.ISubjectController;
import com.company.models.Subject;
import com.company.repositories.interfaces.ISubjectRepository;

import java.util.List;

public class SubjectController implements ISubjectController {
    private final ISubjectRepository subjectDataRepository;

    public SubjectController(ISubjectRepository subjectDataRepository) {
        this.subjectDataRepository = subjectDataRepository;
    }

    @Override
    public String createSubject(int subjectId, String title, int credits) {
        final Subject newSubjectEntity = new Subject(subjectId, title, credits);
        final boolean wasCreatedSuccessfully = subjectDataRepository.createSubject(newSubjectEntity);
        if (!wasCreatedSuccessfully) {
            return "Subject could not be created.";
        }
        return "Subject created successfully.";
    }

    @Override
    public String getSubjectById(int subjectId) {
        final Subject locatedSubjectEntity = subjectDataRepository.getSubjectById(subjectId);
        if (locatedSubjectEntity == null) {
            return "Subject with that identifier was not found.";
        }
        return locatedSubjectEntity.toString();
    }

    @Override
    public String getAllSubjects() {
        final List<Subject> entireSubjectList = subjectDataRepository.getAllSubjects();
        if (entireSubjectList.isEmpty()) {
            return "No subjects found in database.";
        }
        final StringBuilder subjectListOutputBuilder = new StringBuilder();
        int currentDisplayIndex = 0;
        while (currentDisplayIndex < entireSubjectList.size()) {
            subjectListOutputBuilder.append(entireSubjectList.get(currentDisplayIndex).toString());
            subjectListOutputBuilder.append("\n");
            currentDisplayIndex++;
        }
        return subjectListOutputBuilder.toString();
    }

    @Override
    public String updateSubject(int subjectId, String title, int credits) {
        final Subject updatedSubjectEntity = new Subject(subjectId, title, credits);
        final boolean wasUpdatedSuccessfully = subjectDataRepository.updateSubject(updatedSubjectEntity);
        if (!wasUpdatedSuccessfully) {
            return "Subject could not be updated.";
        }
        return "Subject updated successfully.";
    }

    @Override
    public String deleteSubject(int subjectId) {
        final boolean wasDeletedSuccessfully = subjectDataRepository.deleteSubject(subjectId);
        if (!wasDeletedSuccessfully) {
            return "Subject could not be deleted.";
        }
        return "Subject deleted successfully.";
    }
}
