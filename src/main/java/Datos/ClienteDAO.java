package Datos;

import Model.Cliente;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {

    // GUARDAR CLIENTE
    public boolean guardar(Cliente cliente) {

        String sql = """
                INSERT INTO clientes
                (cedula, nombre, primer_apellido, segundo_apellido,
                 telefono, correo, direccion, estado)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?)
                """;

        try (
          Connection con = Conexion.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, cliente.getCedula());
            ps.setString(2, cliente.getNombre());
            ps.setString(3, cliente.getPrimerApellido());
            ps.setString(4, cliente.getSegundoApellido());
            ps.setString(5, cliente.getTelefono());
            ps.setString(6, cliente.getCorreo());
            ps.setString(7, cliente.getDireccion());
            ps.setString(8, cliente.getEstado());

            int filasAfectadas = ps.executeUpdate();

            return filasAfectadas > 0;
        } catch (SQLException e) {

            throw new RuntimeException(
              "Error al guardar el cliente.",
              e
            );
        }
    }

    // LISTAR CLIENTES
    public List<Cliente> listar() {

        List<Cliente> lista = new ArrayList<>();

        String sql = "SELECT * FROM clientes";

        try (
          Connection con = Conexion.conectar(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Cliente c = new Cliente();

                c.setCedula(rs.getString("cedula"));
                c.setNombre(rs.getString("nombre"));
                c.setPrimerApellido(rs.getString("primer_apellido"));
                c.setSegundoApellido(rs.getString("segundo_apellido"));
                c.setTelefono(rs.getString("telefono"));
                c.setCorreo(rs.getString("correo"));
                c.setDireccion(rs.getString("direccion"));
                c.setEstado(rs.getString("estado"));

                lista.add(c);
            }
        } catch (SQLException e) {

            throw new RuntimeException(
              "Error al listar los clientes.",
              e
            );
        }

        return lista;
    }

    // BUSCAR CLIENTE
    public Cliente buscar(String cedula) {

        String sql = "SELECT * FROM clientes WHERE cedula=?";

        try (
          Connection con = Conexion.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, cedula);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    Cliente c = new Cliente();

                    c.setCedula(rs.getString("cedula"));
                    c.setNombre(rs.getString("nombre"));
                    c.setPrimerApellido(rs.getString("primer_apellido"));
                    c.setSegundoApellido(rs.getString("segundo_apellido"));
                    c.setTelefono(rs.getString("telefono"));
                    c.setCorreo(rs.getString("correo"));
                    c.setDireccion(rs.getString("direccion"));
                    c.setEstado(rs.getString("estado"));

                    return c;
                }
            }
        } catch (SQLException e) {

            throw new RuntimeException(
              "Error al buscar el cliente.",
              e
            );
        }

        return null;
    }

    // ACTUALIZAR CLIENTE
    public boolean actualizar(Cliente cliente) {

        String sql = """
                UPDATE clientes SET
                nombre=?,
                primer_apellido=?,
                segundo_apellido=?,
                telefono=?,
                correo=?,
                direccion=?,
                estado=?
                WHERE cedula=?
                """;
        try (
          Connection con = Conexion.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, cliente.getNombre());
            ps.setString(2, cliente.getPrimerApellido());
            ps.setString(3, cliente.getSegundoApellido());
            ps.setString(4, cliente.getTelefono());
            ps.setString(5, cliente.getCorreo());
            ps.setString(6, cliente.getDireccion());
            ps.setString(7, cliente.getEstado());
            ps.setString(8, cliente.getCedula());

            int filasAfectadas = ps.executeUpdate();

            return filasAfectadas > 0;
        } catch (SQLException e) {

            throw new RuntimeException(
              "Error al actualizar el cliente.",
              e
            );
        }
    }

    // ELIMINAR CLIENTE
    public boolean eliminar(String cedula) {

        String sql = "DELETE FROM clientes WHERE cedula=?";

        try (
          Connection con = Conexion.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, cedula);

            int filasAfectadas = ps.executeUpdate();

            return filasAfectadas > 0;
        } catch (SQLException e) {

            throw new RuntimeException(
              "Error al eliminar el cliente.",
              e
            );
        }
    }

    // ACTUALIZAR ESTADO DEL CLIENTE
    public boolean actualizarEstado(String cedula, String estado) {

        String sql = """
        UPDATE clientes
        SET estado=?
        WHERE cedula=?
        """;

        try (
          Connection con = Conexion.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, estado);
            ps.setString(2, cedula);

            int filasAfectadas = ps.executeUpdate();

            return filasAfectadas > 0;
        } catch (SQLException e) {

            throw new RuntimeException(
              "Error al actualizar el estado del cliente.",
              e
            );
        }
    }
    
    // FILTRAR CLIENTES POR CÉDULA
    public List<Cliente> filtrarPorCedula(String cedula) {

        List<Cliente> lista = new ArrayList<>();

        String sql = """
        SELECT *
        FROM clientes
        WHERE cedula LIKE ?
        """;

        try (
          Connection con = Conexion.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "%" + cedula + "%");

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Cliente c = new Cliente();

                    c.setCedula(rs.getString("cedula"));
                    c.setNombre(rs.getString("nombre"));
                    c.setPrimerApellido(rs.getString("primer_apellido"));
                    c.setSegundoApellido(rs.getString("segundo_apellido"));
                    c.setTelefono(rs.getString("telefono"));
                    c.setCorreo(rs.getString("correo"));
                    c.setDireccion(rs.getString("direccion"));
                    c.setEstado(rs.getString("estado"));

                    lista.add(c);
                }
            }
        } catch (SQLException e) {

            throw new RuntimeException(
              "Error al filtrar clientes por cédula.",
              e
            );
        }

        return lista;
    }

    // FILTRAR CLIENTES POR NOMBRE
    public List<Cliente> filtrarPorNombre(String nombre) {

        List<Cliente> lista = new ArrayList<>();

        String sql = """
        SELECT *
        FROM clientes
        WHERE nombre LIKE ?
        """;

        try (
          Connection con = Conexion.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "%" + nombre + "%");

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Cliente c = new Cliente();

                    c.setCedula(rs.getString("cedula"));
                    c.setNombre(rs.getString("nombre"));
                    c.setPrimerApellido(rs.getString("primer_apellido"));
                    c.setSegundoApellido(rs.getString("segundo_apellido"));
                    c.setTelefono(rs.getString("telefono"));
                    c.setCorreo(rs.getString("correo"));
                    c.setDireccion(rs.getString("direccion"));
                    c.setEstado(rs.getString("estado"));

                    lista.add(c);
                }
            }
        } catch (SQLException e) {

            throw new RuntimeException(
              "Error al filtrar clientes por nombre.",
              e
            );
        }
        return lista;
    }
}
