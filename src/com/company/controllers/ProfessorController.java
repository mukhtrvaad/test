package com.company.controllers;

import com.company.controllers.interfaces.IProfessorController;
import com.company.models.Professor;
import com.company.repositories.interfaces.IProfessorRepository;

import java.util.List;

public class ProfessorController implements IProfessorController {
    private final IProfessorRepository professorDataRepository;

    public ProfessorController(IProfessorRepository professorDataRepository) {
        this.professorDataRepository = professorDataRepository;
    }

    @Override
    public String createProfessor(int professorId, String lastName, String department) {
        final Professor newProfessorEntity = new Professor(professorId, lastName, department);
        final boolean wasCreatedSuccessfully = professorDataRepository.createProfessor(newProfessorEntity);
        if (!wasCreatedSuccessfully) {
            return "Professor could not be created.";
        }
        return "Professor created successfully.";
    }

    @Override
    public String getProfessorById(int professorId) {
        final Professor locatedProfessorEntity = professorDataRepository.getProfessorById(professorId);
        if (locatedProfessorEntity == null) {
            return "Professor with that identifier was not found.";
        }
        return locatedProfessorEntity.toString();
    }

    @Override
    public String getAllProfessors() {
        final List<Professor> entireProfessorList = professorDataRepository.getAllProfessors();
        if (entireProfessorList.isEmpty()) {
            return "No professors found in database.";
        }
        final StringBuilder professorListOutputBuilder = new StringBuilder();
        int currentDisplayIndex = 0;
        while (currentDisplayIndex < entireProfessorList.size()) {
            professorListOutputBuilder.append(entireProfessorList.get(currentDisplayIndex).toString());
            professorListOutputBuilder.append("\n");
            currentDisplayIndex++;
        }
        return professorListOutputBuilder.toString();
    }

    @Override
    public String updateProfessor(int professorId, String lastName, String department) {
        final Professor updatedProfessorEntity = new Professor(professorId, lastName, department);
        final boolean wasUpdatedSuccessfully = professorDataRepository.updateProfessor(updatedProfessorEntity);
        if (!wasUpdatedSuccessfully) {
            return "Professor could not be updated.";
        }
        return "Professor updated successfully.";
    }

    @Override
    public String deleteProfessor(int professorId) {
        final boolean wasDeletedSuccessfully = professorDataRepository.deleteProfessor(professorId);
        if (!wasDeletedSuccessfully) {
            return "Professor could not be deleted.";
        }
        return "Professor deleted successfully.";
    }
}
