package ma.bibliotheque.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Classe Singleton pour gérer la connexion à la base de données.
 * Une seule connexion est partagée dans toute l'application.
 */
public class DatabaseConnection {

    private static DatabaseConnection instance;
    private Connection connection;

    // ⚠️ Adapter ces valeurs à votre configuration locale
    private static final String URL = "jdbc:mysql://localhost:3306/bibliotheque";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    /**
     * Constructeur privé (Singleton)
     */
    private DatabaseConnection() {
        try {
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Retourne l'instance unique de DatabaseConnection
     */
    public static DatabaseConnection getInstance() {
        if (instance == null) {
            instance = new DatabaseConnection();
        }
        return instance;
    }

    /**
     * Retourne la connexion SQL
     */
    public Connection getConnection() {
        return connection;
    }
}
