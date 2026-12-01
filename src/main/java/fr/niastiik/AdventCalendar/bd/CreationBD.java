package fr.niastiik.AdventCalendar.bd;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class CreationBD {

    private Connection connection;

    public CreationBD() {
        try {
            InputStream resource = getClass().getClassLoader().getResourceAsStream("data/calendrier.db");

            if (resource == null) {
                throw new RuntimeException("Base de données introuvable !");
            }

            Path dbPath = Paths.get("calendrier.db");

            if (!Files.exists(dbPath)) {
                InputStream input = resource;
                Files.copy(input, dbPath);
            } else {
                resource.close();
            }

            String url = "jdbc:sqlite:" + dbPath.toAbsolutePath();

            this.connection = DriverManager.getConnection(url);

            Statement stmt = this.connection.createStatement();
            stmt.execute("PRAGMA foreign_keys = ON;");

            System.out.println("Connected !");

        } catch (Exception e) {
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
            System.err.println(
                "Erreur à la fermeture de la BD : " + e.getMessage()
            );
        }
    }
}
