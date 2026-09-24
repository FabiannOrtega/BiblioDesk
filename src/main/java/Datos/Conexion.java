package Datos;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Conexion {

    private static final String URL = "jdbc:sqlite:biblioteca.db";

    public static Connection conectar() {
        try {
            Connection conexion = DriverManager.getConnection(URL);
            
            // Activar modo WAL para mejorar la concurrencia
            try (Statement stmt = conexion.createStatement()) {
                stmt.execute("PRAGMA journal_mode = WAL;");
            }

            return conexion;
        } catch (SQLException e) {
            throw new RuntimeException("Error al conectar con la base de datos SQLite.", e);
        }
    }
}