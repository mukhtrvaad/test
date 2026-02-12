package com.company.repositories;

import com.company.data.interfaces.IDB;
import com.company.models.Subject;
import com.company.repositories.interfaces.ISubjectRepository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SubjectRepository implements ISubjectRepository {
    private final IDB databaseConnectionProvider;

    public SubjectRepository(IDB databaseConnectionProvider) {
        this.databaseConnectionProvider = databaseConnectionProvider;
    }

    @Override
    public boolean createSubject(Subject subjectToCreate) {
        final Connection activeDatabaseConnection = databaseConnectionProvider.getConnection();
        try {
            final String insertSubjectQuery = "INSERT INTO subjects(sid, title, credits) VALUES (?, ?, ?)";
            final PreparedStatement preparedInsertStatement = activeDatabaseConnection.prepareStatement(insertSubjectQuery);
            preparedInsertStatement.setInt(1, subjectToCreate.getSubjectUniqueIdentifier());
            preparedInsertStatement.setString(2, subjectToCreate.getSubjectFullTitle());
            preparedInsertStatement.setInt(3, subjectToCreate.getSubjectCreditHours());
            preparedInsertStatement.execute();
            preparedInsertStatement.close();
            return true;
        } catch (SQLException subjectInsertException) {
            System.out.println("Failed to create subject: " + subjectInsertException.getMessage());
        }
        return false;
    }

    @Override
    public Subject getSubjectById(int subjectSearchIdentifier) {
        final Connection activeDatabaseConnection = databaseConnectionProvider.getConnection();
        try {
            final String selectSubjectQuery = "SELECT * FROM subjects WHERE sid = ?";
            final PreparedStatement preparedSelectStatement = activeDatabaseConnection.prepareStatement(selectSubjectQuery);
            preparedSelectStatement.setInt(1, subjectSearchIdentifier);
            final ResultSet retrievedResultSet = preparedSelectStatement.executeQuery();
            if (retrievedResultSet.next()) {
                final int foundSubjectId = retrievedResultSet.getInt("sid");
                final String foundSubjectTitle = retrievedResultSet.getString("title");
                final int foundSubjectCredits = retrievedResultSet.getInt("credits");
                final Subject locatedSubjectRecord = new Subject(foundSubjectId, foundSubjectTitle, foundSubjectCredits);
                preparedSelectStatement.close();
                return locatedSubjectRecord;
            }
            preparedSelectStatement.close();
        } catch (SQLException subjectSelectException) {
            System.out.println("Failed to get subject: " + subjectSelectException.getMessage());
        }
        return null;
    }

    @Override
    public List<Subject> getAllSubjects() {
        final List<Subject> allSubjectsList = new ArrayList<>();
        final Connection activeDatabaseConnection = databaseConnectionProvider.getConnection();
        try {
            final String selectAllSubjectsQuery = "SELECT * FROM subjects";
            final Statement retrievalStatement = activeDatabaseConnection.createStatement();
            final ResultSet retrievedResultSet = retrievalStatement.executeQuery(selectAllSubjectsQuery);
            while (retrievedResultSet.next()) {
                final int currentSubjectId = retrievedResultSet.getInt("sid");
                final String currentSubjectTitle = retrievedResultSet.getString("title");
                final int currentSubjectCredits = retrievedResultSet.getInt("credits");
                final Subject currentSubjectRecord = new Subject(currentSubjectId, currentSubjectTitle, currentSubjectCredits);
                allSubjectsList.add(currentSubjectRecord);
            }
            retrievalStatement.close();
        } catch (SQLException allSubjectsRetrievalException) {
            System.out.println("Failed to retrieve subjects: " + allSubjectsRetrievalException.getMessage());
        }
        return allSubjectsList;
    }

    @Override
    public boolean updateSubject(Subject subjectToUpdate) {
        final Connection activeDatabaseConnection = databaseConnectionProvider.getConnection();
        try {
            final String updateSubjectQuery = "UPDATE subjects SET title = ?, credits = ? WHERE sid = ?";
            final PreparedStatement preparedUpdateStatement = activeDatabaseConnection.prepareStatement(updateSubjectQuery);
            preparedUpdateStatement.setString(1, subjectToUpdate.getSubjectFullTitle());
            preparedUpdateStatement.setInt(2, subjectToUpdate.getSubjectCreditHours());
            preparedUpdateStatement.setInt(3, subjectToUpdate.getSubjectUniqueIdentifier());
            preparedUpdateStatement.execute();
            preparedUpdateStatement.close();
            return true;
        } catch (SQLException subjectUpdateException) {
            System.out.println("Failed to update subject: " + subjectUpdateException.getMessage());
        }
        return false;
    }

    @Override
    public boolean deleteSubject(int subjectDeleteIdentifier) {
        final Connection activeDatabaseConnection = databaseConnectionProvider.getConnection();
        try {
            final String deleteSubjectQuery = "DELETE FROM subjects WHERE sid = ?";
            final PreparedStatement preparedDeleteStatement = activeDatabaseConnection.prepareStatement(deleteSubjectQuery);
            preparedDeleteStatement.setInt(1, subjectDeleteIdentifier);
            preparedDeleteStatement.execute();
            preparedDeleteStatement.close();
            return true;
        } catch (SQLException subjectDeleteException) {
            System.out.println("Failed to delete subject: " + subjectDeleteException.getMessage());
        }
        return false;
    }
}
