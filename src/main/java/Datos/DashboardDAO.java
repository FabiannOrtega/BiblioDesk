package Datos;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

public class DashboardDAO {

    public Map<String, Integer> obtenerMetricas() {

        Map<String, Integer> metricas = new HashMap<>();

        String sql = """
            SELECT

                (SELECT COUNT(*)
                 FROM libros)
                 AS total_libros,

                (SELECT COUNT(*)
                 FROM autores)
                 AS total_autores,

                (SELECT COUNT(*)
                 FROM prestamos)
                 AS total_prestamos,

                (SELECT COUNT(*)
                 FROM clientes)
                 AS total_clientes,

                (SELECT COUNT(*)
                 FROM editoriales)
                 AS total_editoriales,

                (SELECT COUNT(*)
                 FROM clientes
                 WHERE estado = 'MOROSO')
                 AS total_morosos,

                (SELECT COUNT(*)
                 FROM prestamos
                 WHERE estado <> 'DEVUELTO')
                 AS libros_prestados
            """;
        try (
            Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()
        ) {

            if (rs.next()) {

                metricas.put(
                    "total_libros",
                    rs.getInt("total_libros")
                );

                metricas.put(
                    "total_prestamos",
                    rs.getInt("total_prestamos")
                );

                metricas.put(
                    "total_autores",
                    rs.getInt("total_autores")
                );

                metricas.put(
                    "total_clientes",
                    rs.getInt("total_clientes")
                );

                metricas.put(
                    "total_editoriales",
                    rs.getInt("total_editoriales")
                );

                metricas.put(
                    "total_morosos",
                    rs.getInt("total_morosos")
                );

                metricas.put(
                    "libros_prestados",
                    rs.getInt("libros_prestados")
                );
            }
        } catch (SQLException e) {

            throw new RuntimeException(
                "Error al obtener las métricas del dashboard: "
                + e.getMessage(),
                e
            );
        }
        return metricas;
    }
}
