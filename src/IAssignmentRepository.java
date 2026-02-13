import java.util.List;

public interface IAssignmentRepository {
    boolean createAssignment(Assignment assignmentToCreate);
    Assignment getAssignmentById(int assignmentSearchIdentifier);
    List<Assignment> getAllAssignments();
    boolean deleteAssignment(int assignmentDeleteIdentifier);
}
