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
