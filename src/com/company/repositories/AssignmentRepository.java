package com.company.repositories;

import com.company.data.interfaces.IDB;
import com.company.models.Assignment;
import com.company.repositories.interfaces.IAssignmentRepository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AssignmentRepository implements IAssignmentRepository {
    private final IDB databaseConnectionProvider;

    public AssignmentRepository(IDB databaseConnectionProvider) {
        this.databaseConnectionProvider = databaseConnectionProvider;
    }

    @Override
    public boolean createAssignment(Assignment assignmentToCreate) {
        final Connection activeDatabaseConnection = databaseConnectionProvider.getConnection();
        try {
            final String insertAssignmentQuery = "INSERT INTO assignments(aid, pid, sid, trimester) VALUES (?, ?, ?, ?)";
            final PreparedStatement preparedInsertStatement = activeDatabaseConnection.prepareStatement(insertAssignmentQuery);
            preparedInsertStatement.setInt(1, assignmentToCreate.getAssignmentUniqueIdentifier());
            preparedInsertStatement.setInt(2, assignmentToCreate.getAssignedProfessorIdentifier());
            preparedInsertStatement.setInt(3, assignmentToCreate.getAssignedSubjectIdentifier());
            preparedInsertStatement.setInt(4, assignmentToCreate.getAssignmentTrimesterValue());
            preparedInsertStatement.execute();
            preparedInsertStatement.close();
            return true;
        } catch (SQLException assignmentInsertException) {
            System.out.println("Failed to create assignment: " + assignmentInsertException.getMessage());
        }
        return false;
    }

    @Override
    public Assignment getAssignmentById(int assignmentSearchIdentifier) {
        final Connection activeDatabaseConnection = databaseConnectionProvider.getConnection();
        try {
            final String selectAssignmentQuery = "SELECT * FROM assignments WHERE aid = ?";
            final PreparedStatement preparedSelectStatement = activeDatabaseConnection.prepareStatement(selectAssignmentQuery);
            preparedSelectStatement.setInt(1, assignmentSearchIdentifier);
            final ResultSet retrievedResultSet = preparedSelectStatement.executeQuery();
            if (retrievedResultSet.next()) {
                final int foundAssignmentId = retrievedResultSet.getInt("aid");
                final int foundProfessorId = retrievedResultSet.getInt("pid");
                final int foundSubjectId = retrievedResultSet.getInt("sid");
                final int foundTrimesterValue = retrievedResultSet.getInt("trimester");
                final Assignment locatedAssignmentRecord = new Assignment(foundAssignmentId, foundProfessorId, foundSubjectId, foundTrimesterValue);
                preparedSelectStatement.close();
                return locatedAssignmentRecord;
            }
            preparedSelectStatement.close();
        } catch (SQLException assignmentSelectException) {
            System.out.println("Failed to get assignment: " + assignmentSelectException.getMessage());
        }
        return null;
    }

    @Override
    public List<Assignment> getAllAssignments() {
        final List<Assignment> allAssignmentsList = new ArrayList<>();
        final Connection activeDatabaseConnection = databaseConnectionProvider.getConnection();
        try {
            final String selectAllAssignmentsQuery = "SELECT * FROM assignments";
            final Statement retrievalStatement = activeDatabaseConnection.createStatement();
            final ResultSet retrievedResultSet = retrievalStatement.executeQuery(selectAllAssignmentsQuery);
            while (retrievedResultSet.next()) {
                final int currentAssignmentId = retrievedResultSet.getInt("aid");
                final int currentProfessorId = retrievedResultSet.getInt("pid");
                final int currentSubjectId = retrievedResultSet.getInt("sid");
                final int currentTrimesterValue = retrievedResultSet.getInt("trimester");
                final Assignment currentAssignmentRecord = new Assignment(currentAssignmentId, currentProfessorId, currentSubjectId, currentTrimesterValue);
                allAssignmentsList.add(currentAssignmentRecord);
            }
            retrievalStatement.close();
        } catch (SQLException allAssignmentsRetrievalException) {
            System.out.println("Failed to retrieve assignments: " + allAssignmentsRetrievalException.getMessage());
        }
        return allAssignmentsList;
    }

    @Override
    public boolean deleteAssignment(int assignmentDeleteIdentifier) {
        final Connection activeDatabaseConnection = databaseConnectionProvider.getConnection();
        try {
            final String deleteAssignmentQuery = "DELETE FROM assignments WHERE aid = ?";
            final PreparedStatement preparedDeleteStatement = activeDatabaseConnection.prepareStatement(deleteAssignmentQuery);
            preparedDeleteStatement.setInt(1, assignmentDeleteIdentifier);
            preparedDeleteStatement.execute();
            preparedDeleteStatement.close();
            return true;
        } catch (SQLException assignmentDeleteException) {
            System.out.println("Failed to delete assignment: " + assignmentDeleteException.getMessage());
        }
        return false;
    }
}
