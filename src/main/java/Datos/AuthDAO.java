package Datos;
import Model.Usuario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AuthDAO {

    public Usuario login(String usuario, String contrasena) {

        String sql = """
            SELECT cedula, nombre, primer_apellido, segundo_apellido,
                   usuario, estado
            FROM usuarios
            WHERE usuario = ? AND contrasena = ?
        """;

        try (
            Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, usuario);
            ps.setString(2, contrasena);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    Usuario u = new Usuario();

                    u.setCedula(rs.getString("cedula"));
                    u.setNombre(rs.getString("nombre"));
                    u.setPrimerApellido(rs.getString("primer_apellido"));
                    u.setSegundoApellido(rs.getString("segundo_apellido"));
                    u.setUsuario(rs.getString("usuario"));
                    u.setEstado(rs.getString("estado"));

                    return u;
                }
            }
        } catch (SQLException e) {

            throw new RuntimeException(
                "Error al iniciar sesión: " + e.getMessage(),
                e
            );
        }

        return null;
    }
}