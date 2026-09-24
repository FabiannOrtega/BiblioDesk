package Datos;

import Model.Autor;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AutorDAO {

    public boolean guardar(Autor autor) {

        String sql = """
                INSERT INTO autores
                (nombre, primer_apellido, segundo_apellido,
                 nacionalidad, fecha_nacimiento)
                VALUES (?, ?, ?, ?, ?)
                """;
        try (
          Connection con = Conexion.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, autor.getNombre());
            ps.setString(2, autor.getPrimerApellido());
            ps.setString(3, autor.getSegundoApellido());
            ps.setString(4, autor.getNacionalidad());
            ps.setString(5, autor.getFechaNacimiento());

            int filas = ps.executeUpdate();

            return filas > 0;
        } catch (SQLException e) {

            throw new RuntimeException(
              "Error al guardar el autor.",
              e
            );
        }
    }

    public List<Autor> listar() {

        List<Autor> lista = new ArrayList<>();

        String sql = """
                SELECT id, nombre, primer_apellido,
                       segundo_apellido, nacionalidad,
                       fecha_nacimiento
                FROM autores
                """;
        try (
          Connection con = Conexion.conectar(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Autor a = new Autor();

                a.setId(rs.getInt("id"));
                a.setNombre(rs.getString("nombre"));
                a.setPrimerApellido(
                  rs.getString("primer_apellido")
                );
                a.setSegundoApellido(
                  rs.getString("segundo_apellido")
                );
                a.setNacionalidad(
                  rs.getString("nacionalidad")
                );
                a.setFechaNacimiento(
                  rs.getString("fecha_nacimiento")
                );

                lista.add(a);
            }
        } catch (SQLException e) {

            throw new RuntimeException(
              "Error al listar los autores.",
              e
            );
        }
        return lista;
    }

    public Autor buscar(int id) {

        String sql = """
                SELECT id, nombre, primer_apellido,
                       segundo_apellido, nacionalidad,
                       fecha_nacimiento
                FROM autores
                WHERE id = ?
                """;
        try (
          Connection con = Conexion.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    Autor a = new Autor();

                    a.setId(rs.getInt("id"));
                    a.setNombre(rs.getString("nombre"));
                    a.setPrimerApellido(
                      rs.getString("primer_apellido")
                    );
                    a.setSegundoApellido(
                      rs.getString("segundo_apellido")
                    );
                    a.setNacionalidad(
                      rs.getString("nacionalidad")
                    );
                    a.setFechaNacimiento(
                      rs.getString("fecha_nacimiento")
                    );

                    return a;
                }
            }
        } catch (SQLException e) {

            throw new RuntimeException(
              "Error al buscar el autor con ID: " + id,
              e
            );
        }
        return null;
    }

    public boolean actualizar(Autor autor) {

        String sql = """
                UPDATE autores SET
                nombre = ?,
                primer_apellido = ?,
                segundo_apellido = ?,
                nacionalidad = ?,
                fecha_nacimiento = ?
                WHERE id = ?
                """;
        try (
          Connection con = Conexion.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, autor.getNombre());
            ps.setString(2, autor.getPrimerApellido());
            ps.setString(3, autor.getSegundoApellido());
            ps.setString(4, autor.getNacionalidad());
            ps.setString(5, autor.getFechaNacimiento());
            ps.setInt(6, autor.getId());

            int filas = ps.executeUpdate();

            return filas > 0;
        } catch (SQLException e) {

            throw new RuntimeException(
              "Error al actualizar el autor con ID: "
              + autor.getId(),
              e
            );
        }
    }

    public boolean eliminar(int id) {

        String sql = """
                DELETE FROM autores
                WHERE id = ?
                """;
        try (
          Connection con = Conexion.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);

            int filas = ps.executeUpdate();

            return filas > 0;
        } catch (SQLException e) {

            throw new RuntimeException(
              "Error al eliminar el autor con ID: " + id,
              e
            );
        }
    }
    public List<Autor> filtrarPorNombre(String nombre) {

        List<Autor> lista = new ArrayList<>();

        String sql = """
            SELECT id, nombre, primer_apellido,
                   segundo_apellido, nacionalidad,
                   fecha_nacimiento
            FROM autores
            WHERE nombre LIKE ?
            ORDER BY nombre
            """;

        try (
          Connection con = Conexion.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "%" + nombre + "%");

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Autor a = new Autor();

                    a.setId(rs.getInt("id"));

                    a.setNombre(
                      rs.getString("nombre")
                    );

                    a.setPrimerApellido(
                      rs.getString("primer_apellido")
                    );

                    a.setSegundoApellido(
                      rs.getString("segundo_apellido")
                    );

                    a.setNacionalidad(
                      rs.getString("nacionalidad")
                    );

                    a.setFechaNacimiento(
                      rs.getString("fecha_nacimiento")
                    );

                    lista.add(a);
                }
            }

        } catch (SQLException e) {

            throw new RuntimeException(
              "Error al filtrar autores por nombre.",
              e
            );
        }

        return lista;
    }

}
