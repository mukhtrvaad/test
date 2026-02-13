package com.company;

import com.company.controllers.AssignmentController;
import com.company.controllers.ProfessorController;
import com.company.controllers.SubjectController;
import com.company.controllers.interfaces.IAssignmentController;
import com.company.controllers.interfaces.IProfessorController;
import com.company.controllers.interfaces.ISubjectController;
import com.company.data.SQLiteDB;
import com.company.data.interfaces.IDB;
import com.company.repositories.AssignmentRepository;
import com.company.repositories.ProfessorRepository;
import com.company.repositories.SubjectRepository;
import com.company.repositories.interfaces.IAssignmentRepository;
import com.company.repositories.interfaces.IProfessorRepository;
import com.company.repositories.interfaces.ISubjectRepository;

public class Main {
    public static void main(String[] commandLineArguments) {
        final String databaseFileName = "university.db";

        final IDB sqliteDatabaseInstance = new SQLiteDB(databaseFileName);

        final IProfessorRepository professorRepositoryInstance = new ProfessorRepository(sqliteDatabaseInstance);
        final ISubjectRepository subjectRepositoryInstance = new SubjectRepository(sqliteDatabaseInstance);
        final IAssignmentRepository assignmentRepositoryInstance = new AssignmentRepository(sqliteDatabaseInstance);

        final IProfessorController professorControllerInstance = new ProfessorController(professorRepositoryInstance);
        final ISubjectController subjectControllerInstance = new SubjectController(subjectRepositoryInstance);
        final IAssignmentController assignmentControllerInstance = new AssignmentController(assignmentRepositoryInstance);

        final MyApplication universityManagementApplication = new MyApplication(
                professorControllerInstance,
                subjectControllerInstance,
                assignmentControllerInstance
        );

        universityManagementApplication.start();
        sqliteDatabaseInstance.closeConnection();
    }
}
