package Datos;

import Model.Usuario;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {

    // ============================================================
    // GUARDAR USUARIO
    // ============================================================
    public boolean guardar(Usuario usuario) {

        String sql = """
            INSERT INTO usuarios
            (cedula, nombre, primer_apellido, segundo_apellido,
             usuario, contrasena, rol, estado)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?)
            """;

        try (
            Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, usuario.getCedula());
            ps.setString(2, usuario.getNombre());
            ps.setString(3, usuario.getPrimerApellido());
            ps.setString(4, usuario.getSegundoApellido());
            ps.setString(5, usuario.getUsuario());
            ps.setString(6, usuario.getContrasena());
            ps.setString(7, "USUARIO");
            ps.setString(8, usuario.getEstado());

            ps.executeUpdate();

            return true;

        } catch (SQLException e) {

            throw new RuntimeException(
                "Error al guardar el usuario: " + e.getMessage(),
                e
            );
        }
    }

    // ============================================================
    // LISTAR USUARIOS
    // ============================================================
    public List<Usuario> listar() {

        List<Usuario> lista = new ArrayList<>();

        String sql = """
            SELECT cedula, nombre, primer_apellido,
                   segundo_apellido, usuario, contrasena, estado
            FROM usuarios
            """;

        try (
            Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()
        ) {

            while (rs.next()) {

                Usuario u = new Usuario();

                u.setCedula(rs.getString("cedula"));
                u.setNombre(rs.getString("nombre"));
                u.setPrimerApellido(rs.getString("primer_apellido"));
                u.setSegundoApellido(rs.getString("segundo_apellido"));
                u.setUsuario(rs.getString("usuario"));
                u.setContrasena(rs.getString("contrasena"));
                u.setEstado(rs.getString("estado"));

                lista.add(u);
            }

        } catch (SQLException e) {

            throw new RuntimeException(
                "Error al listar los usuarios.",
                e
            );
        }

        return lista;
    }

    // ============================================================
    // BUSCAR USUARIO POR CÉDULA
    // ============================================================
    public Usuario buscar(String cedula) {

        String sql = """
            SELECT cedula, nombre, primer_apellido,
                   segundo_apellido, usuario, contrasena, estado
            FROM usuarios
            WHERE cedula = ?
            """;

        try (
            Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, cedula);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    Usuario u = new Usuario();

                    u.setCedula(rs.getString("cedula"));
                    u.setNombre(rs.getString("nombre"));
                    u.setPrimerApellido(rs.getString("primer_apellido"));
                    u.setSegundoApellido(rs.getString("segundo_apellido"));
                    u.setUsuario(rs.getString("usuario"));

                    // IMPORTANTE:
                    // Ahora sí se carga la contraseña.
                    u.setContrasena(rs.getString("contrasena"));

                    u.setEstado(rs.getString("estado"));

                    return u;
                }
            }

        } catch (SQLException e) {

            throw new RuntimeException(
                "Error al buscar el usuario.",
                e
            );
        }

        return null;
    }

    // ============================================================
    // ACTUALIZAR USUARIO
    // ============================================================
    public boolean actualizar(Usuario usuario) {

        String sql = """
            UPDATE usuarios SET
                nombre = ?,
                primer_apellido = ?,
                segundo_apellido = ?,
                usuario = ?,
                contrasena = ?,
                estado = ?
            WHERE cedula = ?
            """;

        try (
            Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, usuario.getNombre());
            ps.setString(2, usuario.getPrimerApellido());
            ps.setString(3, usuario.getSegundoApellido());
            ps.setString(4, usuario.getUsuario());
            ps.setString(5, usuario.getContrasena());
            ps.setString(6, usuario.getEstado());
            ps.setString(7, usuario.getCedula());

            int filasAfectadas = ps.executeUpdate();

            return filasAfectadas > 0;

        } catch (SQLException e) {

            throw new RuntimeException(
                "Error al actualizar el usuario.",
                e
            );
        }
    }

    // ============================================================
    // ELIMINAR USUARIO
    // ============================================================
    public boolean eliminar(String cedula) {

        String sql = """
            DELETE FROM usuarios
            WHERE cedula = ?
            """;

        try (
            Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, cedula);

            int filasAfectadas = ps.executeUpdate();

            return filasAfectadas > 0;

        } catch (SQLException e) {

            throw new RuntimeException(
                "Error al eliminar el usuario.",
                e
            );
        }
    }

    // ============================================================
    // FILTRAR POR CÉDULA
    // ============================================================
    public List<Usuario> filtrarPorCedula(String cedula) {

        List<Usuario> lista = new ArrayList<>();

        String sql = """
            SELECT cedula, nombre, primer_apellido,
                   segundo_apellido, usuario, contrasena, estado
            FROM usuarios
            WHERE cedula LIKE ?
            """;

        try (
            Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, "%" + cedula + "%");

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Usuario u = new Usuario();

                    u.setCedula(rs.getString("cedula"));
                    u.setNombre(rs.getString("nombre"));
                    u.setPrimerApellido(rs.getString("primer_apellido"));
                    u.setSegundoApellido(rs.getString("segundo_apellido"));
                    u.setUsuario(rs.getString("usuario"));
                    u.setContrasena(rs.getString("contrasena"));
                    u.setEstado(rs.getString("estado"));

                    lista.add(u);
                }
            }

        } catch (SQLException e) {

            throw new RuntimeException(
                "Error al filtrar usuarios por cédula.",
                e
            );
        }

        return lista;
    }

    // ============================================================
    // FILTRAR POR NOMBRE
    // ============================================================
    public List<Usuario> filtrarPorNombre(String nombre) {

        List<Usuario> lista = new ArrayList<>();

        String sql = """
            SELECT cedula, nombre, primer_apellido,
                   segundo_apellido, usuario, contrasena, estado
            FROM usuarios
            WHERE nombre LIKE ?
            """;

        try (
            Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, "%" + nombre + "%");

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Usuario u = new Usuario();

                    u.setCedula(rs.getString("cedula"));
                    u.setNombre(rs.getString("nombre"));
                    u.setPrimerApellido(rs.getString("primer_apellido"));
                    u.setSegundoApellido(rs.getString("segundo_apellido"));
                    u.setUsuario(rs.getString("usuario"));
                    u.setContrasena(rs.getString("contrasena"));
                    u.setEstado(rs.getString("estado"));

                    lista.add(u);
                }
            }

        } catch (SQLException e) {

            throw new RuntimeException(
                "Error al filtrar usuarios por nombre.",
                e
            );
        }

        return lista;
    }
}
