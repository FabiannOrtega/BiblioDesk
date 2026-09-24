package Datos;

import Model.Editorial;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EditorialDAO {

    // =========================================================
    // GUARDAR EDITORIAL
    // =========================================================
    public boolean guardar(Editorial editorial) {

        String sql = """
                INSERT INTO editoriales
                (nombre, pais, telefono, correo)
                VALUES (?, ?, ?, ?)
                """;

        try (
            Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, editorial.getNombre());
            ps.setString(2, editorial.getPais());
            ps.setString(3, editorial.getTelefono());
            ps.setString(4, editorial.getCorreo());

            int filas = ps.executeUpdate();

            return filas > 0;

        } catch (SQLException e) {

            throw new RuntimeException(
                "Error al guardar la editorial.",
                e
            );
        }
    }

    // =========================================================
    // LISTAR EDITORIALES
    // =========================================================
    public List<Editorial> listar() {

        List<Editorial> lista = new ArrayList<>();

        String sql = """
                SELECT id, nombre, pais, telefono, correo
                FROM editoriales
                ORDER BY nombre
                """;

        try (
            Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()
        ) {

            while (rs.next()) {

                Editorial e = new Editorial();

                e.setId(rs.getInt("id"));
                e.setNombre(rs.getString("nombre"));
                e.setPais(rs.getString("pais"));
                e.setTelefono(rs.getString("telefono"));
                e.setCorreo(rs.getString("correo"));

                lista.add(e);
            }

        } catch (SQLException e) {

            throw new RuntimeException(
                "Error al listar las editoriales.",
                e
            );
        }

        return lista;
    }

    // =========================================================
    // BUSCAR EDITORIAL POR ID
    // =========================================================
    public Editorial buscar(int id) {

        String sql = """
                SELECT id, nombre, pais, telefono, correo
                FROM editoriales
                WHERE id = ?
                """;

        try (
            Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    Editorial e = new Editorial();

                    e.setId(rs.getInt("id"));
                    e.setNombre(rs.getString("nombre"));
                    e.setPais(rs.getString("pais"));
                    e.setTelefono(rs.getString("telefono"));
                    e.setCorreo(rs.getString("correo"));

                    return e;
                }
            }

        } catch (SQLException e) {

            throw new RuntimeException(
                "Error al buscar la editorial.",
                e
            );
        }

        return null;
    }

    // =========================================================
    // ACTUALIZAR EDITORIAL
    // =========================================================
    public boolean actualizar(Editorial editorial) {

        String sql = """
                UPDATE editoriales SET
                nombre = ?,
                pais = ?,
                telefono = ?,
                correo = ?
                WHERE id = ?
                """;

        try (
            Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, editorial.getNombre());
            ps.setString(2, editorial.getPais());
            ps.setString(3, editorial.getTelefono());
            ps.setString(4, editorial.getCorreo());
            ps.setInt(5, editorial.getId());

            int filasAfectadas = ps.executeUpdate();

            return filasAfectadas > 0;

        } catch (SQLException e) {

            throw new RuntimeException(
                "Error al actualizar la editorial.",
                e
            );
        }
    }

    // =========================================================
    // FILTRAR POR NOMBRE
    // =========================================================
    public List<Editorial> filtrarPorNombre(String nombre) {

        List<Editorial> lista = new ArrayList<>();

        String sql = """
                SELECT id, nombre, pais, telefono, correo
                FROM editoriales
                WHERE nombre LIKE ?
                ORDER BY nombre
                """;

        try (
            Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, "%" + nombre + "%");

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Editorial e = new Editorial();

                    e.setId(rs.getInt("id"));
                    e.setNombre(rs.getString("nombre"));
                    e.setPais(rs.getString("pais"));
                    e.setTelefono(rs.getString("telefono"));
                    e.setCorreo(rs.getString("correo"));

                    lista.add(e);
                }
            }

        } catch (SQLException e) {

            throw new RuntimeException(
                "Error al filtrar editoriales por nombre.",
                e
            );
        }

        return lista;
    }

    // =========================================================
    // ELIMINAR EDITORIAL
    // =========================================================
    public boolean eliminar(int id) {

        String sql = """
                DELETE FROM editoriales
                WHERE id = ?
                """;

        try (
            Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(1, id);

            int filasAfectadas = ps.executeUpdate();

            return filasAfectadas > 0;

        } catch (SQLException e) {

            throw new RuntimeException(
                "Error al eliminar la editorial.",
                e
            );
        }
    }
}
