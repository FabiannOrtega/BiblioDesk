package Datos;

import Model.Multa;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MultaDAO {

    // ==========================
    // GUARDAR MULTA
    // ==========================
    public boolean guardar(Multa multa) throws Exception {

        String sql = """
            INSERT INTO multas
            (
                prestamo_id,
                monto,
                motivo,
                fecha_multa,
                estado
            )
            VALUES (?, ?, ?, ?, ?)
            """;

        try (
          Connection con = Conexion.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, multa.getPrestamoId());
            ps.setDouble(2, multa.getMonto());
            ps.setString(3, multa.getMotivo());
            ps.setString(4, multa.getFechaMulta());
            ps.setString(5, multa.getEstado());

            int resultado = ps.executeUpdate();

            return resultado > 0;

        } catch (SQLException e) {

            throw new Exception(
              "Error al guardar la multa.",
              e
            );
        }
    }

    // ==========================
    // LISTAR MULTAS
    // ==========================
    public List<Multa> listar() throws Exception {

        List<Multa> lista = new ArrayList<>();

        String sql = """
            SELECT *
            FROM multas
            ORDER BY id DESC
            """;

        try (
          Connection con = Conexion.conectar(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Multa m = convertirResultSet(rs);

                lista.add(m);
            }

            return lista;

        } catch (SQLException e) {

            throw new Exception(
              "Error al listar las multas.",
              e
            );
        }
    }

    // ==========================
    // BUSCAR MULTA POR ID
    // ==========================
    public Multa buscar(int id) throws Exception {

        String sql = """
            SELECT *
            FROM multas
            WHERE id = ?
            """;

        try (
          Connection con = Conexion.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    return convertirResultSet(rs);
                }
            }

            return null;

        } catch (SQLException e) {

            throw new Exception(
              "Error al buscar la multa.",
              e
            );
        }
    }

    // =====================================
    // BUSCAR MULTA POR PRÉSTAMO
    // =====================================
    public Multa buscarPorPrestamo(int prestamoId)
      throws Exception {

        String sql = """
            SELECT *
            FROM multas
            WHERE prestamo_id = ?
            ORDER BY id DESC
            LIMIT 1
            """;

        try (
          Connection con = Conexion.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, prestamoId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    return convertirResultSet(rs);
                }
            }

            return null;

        } catch (SQLException e) {

            throw new Exception(
              "Error al buscar la multa del préstamo.",
              e
            );
        }
    }

    // ==========================
    // ACTUALIZAR MULTA
    // ==========================
    public boolean actualizar(Multa multa)
      throws Exception {

        String sql = """
            UPDATE multas
            SET
                monto = ?,
                motivo = ?,
                fecha_multa = ?,
                estado = ?
            WHERE id = ?
            """;

        try (
          Connection con = Conexion.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, multa.getMonto());
            ps.setString(2, multa.getMotivo());
            ps.setString(3, multa.getFechaMulta());
            ps.setString(4, multa.getEstado());
            ps.setInt(5, multa.getId());

            int resultado = ps.executeUpdate();

            if (resultado == 0) {

                throw new Exception(
                  "La multa no existe."
                );
            }

            return true;

        } catch (SQLException e) {

            throw new Exception(
              "Error al actualizar la multa.",
              e
            );
        }
    }

    // ==========================
    // PAGAR MULTA
    // ==========================
    public boolean pagar(int id)
      throws Exception {

        String sql = """
            UPDATE multas
            SET estado = 'PAGADA'
            WHERE id = ?
            AND estado <> 'PAGADA'
            """;

        try (
          Connection con = Conexion.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int resultado = ps.executeUpdate();

            if (resultado == 0) {

                throw new Exception(
                  "La multa no existe o ya fue pagada."
                );
            }

            return true;
        } catch (SQLException e) {

            throw new Exception(
              "Error al pagar la multa.",
              e
            );
        }
    }

    // ==========================
    // ELIMINAR MULTA
    // ==========================
    public boolean eliminar(int id)
      throws Exception {

        String sql = """
            DELETE FROM multas
            WHERE id = ?
            """;
        try (
          Connection con = Conexion.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int resultado = ps.executeUpdate();

            if (resultado == 0) {

                throw new Exception(
                  "La multa no existe."
                );
            }

            return true;
        } catch (SQLException e) {

            throw new Exception(
              "Error al eliminar la multa.",
              e
            );
        }
    }

    // =====================================
    // LISTAR MULTAS PENDIENTES DEL CLIENTE
    // =====================================
    public List<Multa> listarPendientesPorCliente(
      String clienteCedula
    ) throws Exception {

        List<Multa> lista = new ArrayList<>();

        String sql = """
            SELECT m.*
            FROM multas m
            INNER JOIN prestamos p
                ON m.prestamo_id = p.id
            WHERE p.cliente_cedula = ?
            AND m.estado = 'PENDIENTE'
            ORDER BY m.id DESC
            """;
        try (
          Connection con = Conexion.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, clienteCedula);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Multa m = convertirResultSet(rs);

                    lista.add(m);
                }
            }

            return lista;
        } catch (SQLException e) {

            throw new Exception(
              "Error al consultar las multas pendientes del cliente.",
              e
            );
        }
    }

    // ==========================================
    // OBTENER CÉDULA DEL CLIENTE POR MULTA
    // ==========================================
    public String buscarCedulaClientePorMulta(
      int multaId
    ) throws Exception {

        String sql = """
            SELECT p.cliente_cedula
            FROM multas m
            INNER JOIN prestamos p
                ON m.prestamo_id = p.id
            WHERE m.id = ?
            """;
        try (
          Connection con = Conexion.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, multaId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    return rs.getString("cliente_cedula");
                }
            }

            return null;
        } catch (SQLException e) {

            throw new Exception(
              "Error al obtener la cédula del cliente por la multa.",
              e
            );
        }
    }

    // =====================================
    // CONVERTIR RESULTSET A MULTA
    // =====================================
    private Multa convertirResultSet(
      ResultSet rs
    ) throws SQLException {

        Multa m = new Multa();

        m.setId(
          rs.getInt("id")
        );

        m.setPrestamoId(
          rs.getInt("prestamo_id")
        );

        m.setMonto(
          rs.getDouble("monto")
        );

        m.setMotivo(
          rs.getString("motivo")
        );

        m.setFechaMulta(
          rs.getString("fecha_multa")
        );

        m.setEstado(
          rs.getString("estado")
        );

        return m;
    }

    public boolean actualizarEstado(String cedula, String estado) {

        String sql = """
        UPDATE clientes
        SET estado = ?
        WHERE cedula = ?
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
    // ==========================================
    // LISTAR TODAS LAS MULTAS PENDIENTES
    // ==========================================
    public List<Multa> listarTodasPendientes() throws Exception {

        List<Multa> lista = new ArrayList<>();

        String sql = """
        SELECT *
        FROM multas
        WHERE estado = 'PENDIENTE'
        ORDER BY id DESC
        """;

        try (
          Connection con = Conexion.conectar(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Multa m = convertirResultSet(rs);

                lista.add(m);
            }

            return lista;
        } catch (SQLException e) {

            throw new Exception(
              "Error al listar las multas pendientes.",
              e
            );
        }
    }
}
