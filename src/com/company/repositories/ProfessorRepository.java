package com.company.repositories;

import com.company.data.interfaces.IDB;
import com.company.models.Professor;
import com.company.repositories.interfaces.IProfessorRepository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProfessorRepository implements IProfessorRepository {
    private final IDB databaseConnectionProvider;

    public ProfessorRepository(IDB databaseConnectionProvider) {
        this.databaseConnectionProvider = databaseConnectionProvider;
    }

    @Override
    public boolean createProfessor(Professor professorToCreate) {
        final Connection activeDatabaseConnection = databaseConnectionProvider.getConnection();
        try {
            final String insertProfessorQuery = "INSERT INTO professors(pid, lastname, department) VALUES (?, ?, ?)";
            final PreparedStatement preparedInsertStatement = activeDatabaseConnection.prepareStatement(insertProfessorQuery);
            preparedInsertStatement.setInt(1, professorToCreate.getProfessorUniqueIdentifier());
            preparedInsertStatement.setString(2, professorToCreate.getProfessorFamilyName());
            preparedInsertStatement.setString(3, professorToCreate.getProfessorDepartmentAffiliation());
            preparedInsertStatement.execute();
            preparedInsertStatement.close();
            return true;
        } catch (SQLException professorInsertException) {
            System.out.println("Failed to create professor: " + professorInsertException.getMessage());
        }
        return false;
    }

    @Override
    public Professor getProfessorById(int professorSearchIdentifier) {
        final Connection activeDatabaseConnection = databaseConnectionProvider.getConnection();
        try {
            final String selectProfessorQuery = "SELECT * FROM professors WHERE pid = ?";
            final PreparedStatement preparedSelectStatement = activeDatabaseConnection.prepareStatement(selectProfessorQuery);
            preparedSelectStatement.setInt(1, professorSearchIdentifier);
            final ResultSet retrievedResultSet = preparedSelectStatement.executeQuery();
            if (retrievedResultSet.next()) {
                final int foundProfessorId = retrievedResultSet.getInt("pid");
                final String foundProfessorLastName = retrievedResultSet.getString("lastname");
                final String foundProfessorDepartment = retrievedResultSet.getString("department");
                final Professor locatedProfessorRecord = new Professor(foundProfessorId, foundProfessorLastName, foundProfessorDepartment);
                preparedSelectStatement.close();
                return locatedProfessorRecord;
            }
            preparedSelectStatement.close();
        } catch (SQLException professorSelectException) {
            System.out.println("Failed to get professor: " + professorSelectException.getMessage());
        }
        return null;
    }

    @Override
    public List<Professor> getAllProfessors() {
        final List<Professor> allProfessorsList = new ArrayList<>();
        final Connection activeDatabaseConnection = databaseConnectionProvider.getConnection();
        try {
            final String selectAllProfessorsQuery = "SELECT * FROM professors";
            final Statement retrievalStatement = activeDatabaseConnection.createStatement();
            final ResultSet retrievedResultSet = retrievalStatement.executeQuery(selectAllProfessorsQuery);
            while (retrievedResultSet.next()) {
                final int currentProfessorId = retrievedResultSet.getInt("pid");
                final String currentProfessorLastName = retrievedResultSet.getString("lastname");
                final String currentProfessorDepartment = retrievedResultSet.getString("department");
                final Professor currentProfessorRecord = new Professor(currentProfessorId, currentProfessorLastName, currentProfessorDepartment);
                allProfessorsList.add(currentProfessorRecord);
            }
            retrievalStatement.close();
        } catch (SQLException allProfessorsRetrievalException) {
            System.out.println("Failed to retrieve professors: " + allProfessorsRetrievalException.getMessage());
        }
        return allProfessorsList;
    }

    @Override
    public boolean updateProfessor(Professor professorToUpdate) {
        final Connection activeDatabaseConnection = databaseConnectionProvider.getConnection();
        try {
            final String updateProfessorQuery = "UPDATE professors SET lastname = ?, department = ? WHERE pid = ?";
            final PreparedStatement preparedUpdateStatement = activeDatabaseConnection.prepareStatement(updateProfessorQuery);
            preparedUpdateStatement.setString(1, professorToUpdate.getProfessorFamilyName());
            preparedUpdateStatement.setString(2, professorToUpdate.getProfessorDepartmentAffiliation());
            preparedUpdateStatement.setInt(3, professorToUpdate.getProfessorUniqueIdentifier());
            preparedUpdateStatement.execute();
            preparedUpdateStatement.close();
            return true;
        } catch (SQLException professorUpdateException) {
            System.out.println("Failed to update professor: " + professorUpdateException.getMessage());
        }
        return false;
    }

    @Override
    public boolean deleteProfessor(int professorDeleteIdentifier) {
        final Connection activeDatabaseConnection = databaseConnectionProvider.getConnection();
        try {
            final String deleteProfessorQuery = "DELETE FROM professors WHERE pid = ?";
            final PreparedStatement preparedDeleteStatement = activeDatabaseConnection.prepareStatement(deleteProfessorQuery);
            preparedDeleteStatement.setInt(1, professorDeleteIdentifier);
            preparedDeleteStatement.execute();
            preparedDeleteStatement.close();
            return true;
        } catch (SQLException professorDeleteException) {
            System.out.println("Failed to delete professor: " + professorDeleteException.getMessage());
        }
        return false;
    }
}
