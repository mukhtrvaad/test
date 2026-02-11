package com.company.data;

import com.company.data.interfaces.IDB;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class SQLiteDB implements IDB {
    private Connection activeDatabaseConnection;
    private final String databaseFilePath;

    public SQLiteDB(String databaseFilePath) {
        this.databaseFilePath = databaseFilePath;
    }

    @Override
    public Connection getConnection() {
        try {
            if (activeDatabaseConnection != null && !activeDatabaseConnection.isClosed()) {
                return activeDatabaseConnection;
            }
            Class.forName("org.sqlite.JDBC");
            final String fullConnectionUrl = "jdbc:sqlite:" + databaseFilePath;
            activeDatabaseConnection = DriverManager.getConnection(fullConnectionUrl);
            initializeDatabaseTables();
        } catch (ClassNotFoundException driverNotFoundException) {
            System.out.println("SQLite driver was not found: " + driverNotFoundException.getMessage());
        } catch (SQLException databaseConnectionException) {
            System.out.println("Connection failed: " + databaseConnectionException.getMessage());
        }
        return activeDatabaseConnection;
    }

    private void initializeDatabaseTables() {
        try {
            final Statement tableCreationStatement = activeDatabaseConnection.createStatement();

            final String professorTableDefinition = "CREATE TABLE IF NOT EXISTS professors(" +
                    "pid INT PRIMARY KEY, " +
                    "lastname VARCHAR(50), " +
                    "department VARCHAR(50))";
            tableCreationStatement.execute(professorTableDefinition);

            final String subjectTableDefinition = "CREATE TABLE IF NOT EXISTS subjects(" +
                    "sid INT PRIMARY KEY, " +
                    "title VARCHAR(50), " +
                    "credits INT)";
            tableCreationStatement.execute(subjectTableDefinition);

            final String assignmentTableDefinition = "CREATE TABLE IF NOT EXISTS assignments(" +
                    "aid INT, " +
                    "pid INT, " +
                    "sid INT, " +
                    "trimester INT, " +
                    "PRIMARY KEY (aid), " +
                    "FOREIGN KEY (pid) REFERENCES professors, " +
                    "FOREIGN KEY (sid) REFERENCES subjects)";
            tableCreationStatement.execute(assignmentTableDefinition);

            tableCreationStatement.close();
        } catch (SQLException tableCreationException) {
            System.out.println("Table creation failed: " + tableCreationException.getMessage());
        }
    }

    @Override
    public void closeConnection() {
        if (activeDatabaseConnection == null) {
            return;
        }
        try {
            activeDatabaseConnection.close();
        } catch (SQLException connectionCloseException) {
            System.out.println("Error closing connection: " + connectionCloseException.getMessage());
        }
    }
}
