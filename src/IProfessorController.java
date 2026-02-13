public interface IProfessorController {
    String createProfessor(int professorId, String lastName, String department);
    String getProfessorById(int professorId);
    String getAllProfessors();
    String updateProfessor(int professorId, String lastName, String department);
    String deleteProfessor(int professorId);
}
