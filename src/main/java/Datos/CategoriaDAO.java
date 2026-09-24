package Datos;

import Model.Categoria;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CategoriaDAO {

    // =========================================================
    // GUARDAR CATEGORÍA
    // =========================================================
    public boolean guardar(Categoria categoria) {

        String sql = """
                INSERT INTO categorias
                (nombre, descripcion)
                VALUES (?, ?)
                """;

        try (
            Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(
                1,
                categoria.getNombre()
            );

            ps.setString(
                2,
                categoria.getDescripcion()
            );

            int filas = ps.executeUpdate();

            return filas > 0;

        } catch (SQLException e) {

            throw new RuntimeException(
                "Error al guardar la categoría.",
                e
            );
        }
    }


    // =========================================================
    // LISTAR CATEGORÍAS
    // =========================================================
    public List<Categoria> listar() {

        List<Categoria> lista = new ArrayList<>();

        String sql = """
                SELECT
                    id,
                    nombre,
                    descripcion
                FROM categorias
                ORDER BY nombre
                """;

        try (
            Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()
        ) {

            while (rs.next()) {

                Categoria c = new Categoria();

                c.setId(
                    rs.getInt("id")
                );

                c.setNombre(
                    rs.getString("nombre")
                );

                c.setDescripcion(
                    rs.getString("descripcion")
                );

                lista.add(c);
            }

        } catch (SQLException e) {

            throw new RuntimeException(
                "Error al listar las categorías.",
                e
            );
        }

        return lista;
    }


    // =========================================================
    // BUSCAR CATEGORÍA POR ID
    // =========================================================
    public Categoria buscar(int id) {

        String sql = """
                SELECT
                    id,
                    nombre,
                    descripcion
                FROM categorias
                WHERE id = ?
                """;

        try (
            Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(
                1,
                id
            );

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    Categoria c = new Categoria();

                    c.setId(
                        rs.getInt("id")
                    );

                    c.setNombre(
                        rs.getString("nombre")
                    );

                    c.setDescripcion(
                        rs.getString("descripcion")
                    );

                    return c;
                }
            }

        } catch (SQLException e) {

            throw new RuntimeException(
                "Error al buscar la categoría con ID: "
                + id,
                e
            );
        }

        return null;
    }


    // =========================================================
    // FILTRAR CATEGORÍAS POR NOMBRE
    // =========================================================
    public List<Categoria> filtrarPorNombre(
        String nombre
    ) {

        List<Categoria> lista = new ArrayList<>();

        String sql = """
                SELECT
                    id,
                    nombre,
                    descripcion
                FROM categorias
                WHERE nombre LIKE ?
                ORDER BY nombre
                """;

        try (
            Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(
                1,
                "%" + nombre + "%"
            );

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Categoria c = new Categoria();

                    c.setId(
                        rs.getInt("id")
                    );

                    c.setNombre(
                        rs.getString("nombre")
                    );

                    c.setDescripcion(
                        rs.getString("descripcion")
                    );

                    lista.add(c);
                }
            }

        } catch (SQLException e) {

            throw new RuntimeException(
                "Error al filtrar categorías por nombre.",
                e
            );
        }

        return lista;
    }


    // =========================================================
    // ACTUALIZAR CATEGORÍA
    // =========================================================
    public boolean actualizar(Categoria categoria) {

        String sql = """
                UPDATE categorias SET
                    nombre = ?,
                    descripcion = ?
                WHERE id = ?
                """;

        try (
            Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(
                1,
                categoria.getNombre()
            );

            ps.setString(
                2,
                categoria.getDescripcion()
            );

            ps.setInt(
                3,
                categoria.getId()
            );

            int filas = ps.executeUpdate();

            return filas > 0;

        } catch (SQLException e) {

            throw new RuntimeException(
                "Error al actualizar la categoría con ID: "
                + categoria.getId(),
                e
            );
        }
    }


    // =========================================================
    // ELIMINAR CATEGORÍA
    // =========================================================
    public boolean eliminar(int id) {

        String sql = """
                DELETE FROM categorias
                WHERE id = ?
                """;

        try (
            Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setInt(
                1,
                id
            );

            int filas = ps.executeUpdate();

            return filas > 0;

        } catch (SQLException e) {

            throw new RuntimeException(
                "Error al eliminar la categoría con ID: "
                + id,
                e
            );
        }
    }
}
