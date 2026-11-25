package fr.niastiik.AdventCalendar.bd;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class CreationBD {

    private static final String URL = "jdbc:sqlite:src/resources/data/base.db";
    private Connection connection;

    public CreationBD() {
        try {
            this.connection = DriverManager.getConnection(URL);

            try (Statement stmt = this.connection.createStatement()) {
                stmt.execute("PRAGMA foreign_keys = ON;");
            }
            System.out.println("Connected !");
        } catch (SQLException e) {
            throw new RuntimeException("Erreur lors de l'initialisation de la base SQLite", e);
        }
    }

    public Connection getConnection() {
        return this.connection;
    }

    public void fermer() {
        try {
            if (this.connection != null && !this.connection.isClosed()) {
                this.connection.close();
            }
        } catch (SQLException e) {
            System.err.println("Erreur à la fermeture de la BD : " + e.getMessage());
        }
    }
}