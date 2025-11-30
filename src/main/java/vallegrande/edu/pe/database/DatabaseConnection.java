package vallegrande.edu.pe.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    private static final String URL = "jdbc:mysql://localhost:33060/wawalu_db";
    private static final String USER = "root";
    private static final String PASSWORD = "1234";
    public static Connection getConnection() throws SQLException {
        // Allow overriding via environment variable DB_URL (e.g. jdbc:mysql://host:3306/db)
        String envUrl = System.getenv("DB_URL");
        String[] candidateUrls;

        if (envUrl != null && !envUrl.isBlank()) {
            candidateUrls = new String[] { envUrl };
        } else {
            // Try the default URL first, then fall back to common MySQL port 3306
            candidateUrls = new String[] { URL, URL.replace(":33060", ":3306") };
        }

        SQLException lastEx = null;
        for (String tryUrl : candidateUrls) {
            try {
                System.out.println("Intentando conectar a la base de datos en: " + tryUrl);
                Connection conn = DriverManager.getConnection(tryUrl, USER, PASSWORD);
                System.out.println("Conexión exitosa a la base de datos en: " + tryUrl);
                return conn;
            } catch (SQLException e) {
                System.err.println("No se pudo conectar usando URL: " + tryUrl + " -> " + e.getMessage());
                lastEx = e;
            }
        }

        System.err.println("Error crítico: No se pudo conectar a la base de datos con las URLs intentadas.");
        System.err.println("Revise la variable de entorno DB_URL o la configuración en DatabaseConnection.java");
        if (lastEx != null) {
            throw lastEx;
        }
        // fallback, should not reach here
        throw new SQLException("No se pudo determinar una URL válida para la conexión.");
    }
}