package com.company;

import com.company.controllers.interfaces.IAssignmentController;
import com.company.controllers.interfaces.IProfessorController;
import com.company.controllers.interfaces.ISubjectController;

import java.util.InputMismatchException;
import java.util.Scanner;

public class MyApplication {
    private final IProfessorController professorOperationsController;
    private final ISubjectController subjectOperationsController;
    private final IAssignmentController assignmentOperationsController;
    private final Scanner userInputScanner;

    public MyApplication(IProfessorController professorOperationsController,
                         ISubjectController subjectOperationsController,
                         IAssignmentController assignmentOperationsController) {
        this.professorOperationsController = professorOperationsController;
        this.subjectOperationsController = subjectOperationsController;
        this.assignmentOperationsController = assignmentOperationsController;
        this.userInputScanner = new Scanner(System.in);
    }

    public void start() {
        boolean applicationIsRunning = true;
        while (applicationIsRunning) {
            displayMainMenuOptions();
            final int selectedMenuOption = readUserIntegerChoice();
            if (selectedMenuOption < 0) {
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }
            switch (selectedMenuOption) {
                case 1:
                    handleProfessorSubmenu();
                    break;
                case 2:
                    handleSubjectSubmenu();
                    break;
                case 3:
                    handleAssignmentSubmenu();
                    break;
                case 0:
                    applicationIsRunning = false;
                    break;
                default:
                    System.out.println("Unknown option selected.");
                    break;
            }
        }
        System.out.println("Application terminated.");
    }

    private void displayMainMenuOptions() {
        System.out.println("\n=== University Management System ===");
        System.out.println("1. Manage Professors");
        System.out.println("2. Manage Subjects");
        System.out.println("3. Manage Assignments");
        System.out.println("0. Exit");
        System.out.print("Select option: ");
    }

    private int readUserIntegerChoice() {
        try {
            return userInputScanner.nextInt();
        } catch (InputMismatchException invalidInputException) {
            userInputScanner.nextLine();
            return -1;
        }
    }

    private String readUserStringInput() {
        return userInputScanner.nextLine();
    }

    private int parseIntegerFromUserInput(String rawInputText) {
        try {
            return Integer.parseInt(rawInputText.trim());
        } catch (NumberFormatException badFormatException) {
            return -1;
        }
    }

    private void handleProfessorSubmenu() {
        System.out.println("\n--- Professor Menu ---");
        System.out.println("1. View all professors");
        System.out.println("2. View professor by ID");
        System.out.println("3. Add professor");
        System.out.println("4. Update professor");
        System.out.println("5. Delete professor");
        System.out.print("Select option: ");

        final int selectedProfessorAction = readUserIntegerChoice();
        userInputScanner.nextLine();

        switch (selectedProfessorAction) {
            case 1:
                executeViewAllProfessors();
                break;
            case 2:
                executeViewProfessorById();
                break;
            case 3:
                executeAddNewProfessor();
                break;
            case 4:
                executeUpdateExistingProfessor();
                break;
            case 5:
                executeDeleteExistingProfessor();
                break;
            default:
                System.out.println("Unknown professor action.");
                break;
        }
    }

    private void executeViewAllProfessors() {
        final String allProfessorsOutput = professorOperationsController.getAllProfessors();
        System.out.println(allProfessorsOutput);
    }

    private void executeViewProfessorById() {
        System.out.print("Enter professor ID: ");
        final String professorIdInputText = readUserStringInput();
        final int parsedProfessorIdentifier = parseIntegerFromUserInput(professorIdInputText);
        if (parsedProfessorIdentifier < 0) {
            System.out.println("Invalid ID entered.");
            return;
        }
        final String professorLookupResult = professorOperationsController.getProfessorById(parsedProfessorIdentifier);
        System.out.println(professorLookupResult);
    }

    private void executeAddNewProfessor() {
        System.out.print("Enter professor ID: ");
        final String professorIdInputText = readUserStringInput();
        final int parsedProfessorId = Integer.parseInt(professorIdInputText);

        System.out.print("Enter last name: ");
        final String enteredLastName = readUserStringInput();

        System.out.print("Enter department: ");
        final String enteredDepartment = readUserStringInput();

        final String creationResultMessage = professorOperationsController.createProfessor(parsedProfessorId, enteredLastName, enteredDepartment);
        System.out.println(creationResultMessage);
    }

    private void executeUpdateExistingProfessor() {
        System.out.print("Enter professor ID to update: ");
        final String professorIdInputText = readUserStringInput();
        final int parsedProfessorId = Integer.parseInt(professorIdInputText);

        System.out.print("Enter new last name: ");
        final String enteredNewLastName = readUserStringInput();

        System.out.print("Enter new department: ");
        final String enteredNewDepartment = readUserStringInput();

        final String updateResultMessage = professorOperationsController.updateProfessor(parsedProfessorId, enteredNewLastName, enteredNewDepartment);
        System.out.println(updateResultMessage);
    }

    private void executeDeleteExistingProfessor() {
        System.out.print("Enter professor ID to delete: ");
        final String professorIdInputText = readUserStringInput();
        final int parsedProfessorId = Integer.parseInt(professorIdInputText);

        final String deletionResultMessage = professorOperationsController.deleteProfessor(parsedProfessorId);
        System.out.println(deletionResultMessage);
    }

    private void handleSubjectSubmenu() {
        System.out.println("\n--- Subject Menu ---");
        System.out.println("1. View all subjects");
        System.out.println("2. View subject by ID");
        System.out.println("3. Add subject");
        System.out.println("4. Update subject");
        System.out.println("5. Delete subject");
        System.out.print("Select option: ");

        final int selectedSubjectAction = readUserIntegerChoice();
        userInputScanner.nextLine();

        switch (selectedSubjectAction) {
            case 1:
                executeViewAllSubjects();
                break;
            case 2:
                executeViewSubjectById();
                break;
            case 3:
                executeAddNewSubject();
                break;
            case 4:
                executeUpdateExistingSubject();
                break;
            case 5:
                executeDeleteExistingSubject();
                break;
            default:
                System.out.println("Unknown subject action.");
                break;
        }
    }

    private void executeViewAllSubjects() {
        final String allSubjectsOutput = subjectOperationsController.getAllSubjects();
        System.out.println(allSubjectsOutput);
    }

    private void executeViewSubjectById() {
        System.out.print("Enter subject ID: ");
        final String subjectIdInputText = readUserStringInput();
        final int parsedSubjectIdentifier = parseIntegerFromUserInput(subjectIdInputText);
        if (parsedSubjectIdentifier < 0) {
            System.out.println("Invalid ID entered.");
            return;
        }
        final String subjectLookupResult = subjectOperationsController.getSubjectById(parsedSubjectIdentifier);
        System.out.println(subjectLookupResult);
    }

    private void executeAddNewSubject() {
        System.out.print("Enter subject ID: ");
        final String subjectIdInputText = readUserStringInput();
        final int parsedSubjectId = Integer.parseInt(subjectIdInputText);

        System.out.print("Enter title: ");
        final String enteredTitle = readUserStringInput();

        System.out.print("Enter credits: ");
        final String creditsInputText = readUserStringInput();
        final int parsedCreditsValue = Integer.parseInt(creditsInputText);

        final String creationResultMessage = subjectOperationsController.createSubject(parsedSubjectId, enteredTitle, parsedCreditsValue);
        System.out.println(creationResultMessage);
    }

    private void executeUpdateExistingSubject() {
        System.out.print("Enter subject ID to update: ");
        final String subjectIdInputText = readUserStringInput();
        final int parsedSubjectId = Integer.parseInt(subjectIdInputText);

        System.out.print("Enter new title: ");
        final String enteredNewTitle = readUserStringInput();

        System.out.print("Enter new credits: ");
        final String creditsInputText = readUserStringInput();
        final int parsedNewCreditsValue = Integer.parseInt(creditsInputText);

        final String updateResultMessage = subjectOperationsController.updateSubject(parsedSubjectId, enteredNewTitle, parsedNewCreditsValue);
        System.out.println(updateResultMessage);
    }

    private void executeDeleteExistingSubject() {
        System.out.print("Enter subject ID to delete: ");
        final String subjectIdInputText = readUserStringInput();
        final int parsedSubjectId = Integer.parseInt(subjectIdInputText);

        final String deletionResultMessage = subjectOperationsController.deleteSubject(parsedSubjectId);
        System.out.println(deletionResultMessage);
    }

    private void handleAssignmentSubmenu() {
        System.out.println("\n--- Assignment Menu ---");
        System.out.println("1. View all assignments");
        System.out.println("2. View assignment by ID");
        System.out.println("3. Add assignment");
        System.out.println("4. Delete assignment");
        System.out.print("Select option: ");

        final int selectedAssignmentAction = readUserIntegerChoice();
        userInputScanner.nextLine();

        switch (selectedAssignmentAction) {
            case 1:
                executeViewAllAssignments();
                break;
            case 2:
                executeViewAssignmentById();
                break;
            case 3:
                executeAddNewAssignment();
                break;
            case 4:
                executeDeleteExistingAssignment();
                break;
            default:
                System.out.println("Unknown assignment action.");
                break;
        }
    }

    private void executeViewAllAssignments() {
        final String allAssignmentsOutput = assignmentOperationsController.getAllAssignments();
        System.out.println(allAssignmentsOutput);
    }

    private void executeViewAssignmentById() {
        System.out.print("Enter assignment ID: ");
        final String assignmentIdInputText = readUserStringInput();
        final int parsedAssignmentIdentifier = parseIntegerFromUserInput(assignmentIdInputText);
        if (parsedAssignmentIdentifier < 0) {
            System.out.println("Invalid ID entered.");
            return;
        }
        final String assignmentLookupResult = assignmentOperationsController.getAssignmentById(parsedAssignmentIdentifier);
        System.out.println(assignmentLookupResult);
    }

    private void executeAddNewAssignment() {
        System.out.print("Enter assignment ID: ");
        final String assignmentIdInputText = readUserStringInput();
        final int parsedAssignmentId = Integer.parseInt(assignmentIdInputText);

        System.out.print("Enter professor ID: ");
        final String professorIdInputText = readUserStringInput();
        final int parsedProfessorId = Integer.parseInt(professorIdInputText);

        System.out.print("Enter subject ID: ");
        final String subjectIdInputText = readUserStringInput();
        final int parsedSubjectId = Integer.parseInt(subjectIdInputText);

        System.out.print("Enter trimester: ");
        final String trimesterInputText = readUserStringInput();
        final int parsedTrimesterValue = Integer.parseInt(trimesterInputText);

        final String creationResultMessage = assignmentOperationsController.createAssignment(parsedAssignmentId, parsedProfessorId, parsedSubjectId, parsedTrimesterValue);
        System.out.println(creationResultMessage);
    }

    private void executeDeleteExistingAssignment() {
        System.out.print("Enter assignment ID to delete: ");
        final String assignmentIdInputText = readUserStringInput();
        final int parsedAssignmentId = Integer.parseInt(assignmentIdInputText);

        final String deletionResultMessage = assignmentOperationsController.deleteAssignment(parsedAssignmentId);
        System.out.println(deletionResultMessage);
    }
}
