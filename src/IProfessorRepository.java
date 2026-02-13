import java.util.List;

public interface IProfessorRepository {
    boolean createProfessor(Professor professorToCreate);
    Professor getProfessorById(int professorSearchIdentifier);
    List<Professor> getAllProfessors();
    boolean updateProfessor(Professor professorToUpdate);
    boolean deleteProfessor(int professorDeleteIdentifier);
}
