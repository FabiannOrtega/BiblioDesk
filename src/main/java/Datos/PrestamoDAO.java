package Datos;
import Model.Prestamo;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PrestamoDAO {

    // =====================================
    // GUARDAR PRESTAMO
    // Resta 1 disponible
    // Guarda el préstamo
    // =====================================
    public boolean guardar(Prestamo prestamo) throws Exception {

        Connection con = null;

        try {

            con = Conexion.conectar();
            con.setAutoCommit(false);

            String sqlInventario = """
            UPDATE inventario
            SET disponibles = disponibles - 1
            WHERE libro_isbn = ?
            AND disponibles > 0
            """;

            PreparedStatement psInventario
              = con.prepareStatement(sqlInventario);

            psInventario.setString(
              1,
              prestamo.getLibroIsbn()
            );

            int resultado
              = psInventario.executeUpdate();

            if (resultado == 0) {

                throw new Exception(
                  "No hay ejemplares disponibles."
                );
            }

            String sqlPrestamo = """
            INSERT INTO prestamos
            (
                cliente_cedula,
                libro_isbn,
                usuario_cedula,
                fecha_prestamo,
                fecha_limite,
                fecha_devolucion,
                estado
            )
            VALUES (?,?,?,?,?,?,?)
            """;

            PreparedStatement psPrestamo
              = con.prepareStatement(sqlPrestamo);

            psPrestamo.setString(
              1,
              prestamo.getClienteCedula()
            );

            psPrestamo.setString(
              2,
              prestamo.getLibroIsbn()
            );

            psPrestamo.setString(
              3,
              prestamo.getUsuarioCedula()
            );

            psPrestamo.setString(
              4,
              prestamo.getFechaPrestamo()
            );

            psPrestamo.setString(
              5,
              prestamo.getFechaLimite()
            );

            psPrestamo.setString(
              6,
              null
            );

            psPrestamo.setString(
              7,
              "PRESTADO"
            );

            psPrestamo.executeUpdate();

            con.commit();

            return true;

        } catch (Exception e) {

            if (con != null) {
                try {
                    con.rollback();
                } catch (SQLException ex) {
                }
            }

            throw e;

        } finally {

            if (con != null) {
                try {
                    con.setAutoCommit(true);
                    con.close();
                } catch (SQLException e) {
                }
            }
        }
    }
    // =====================================
    // LISTAR PRESTAMOS
    // =====================================

    public List<Prestamo> listar() {

        List<Prestamo> lista
          = new ArrayList<>();

        String sql = """
            SELECT *
            FROM prestamos
            ORDER BY id DESC
            """;

        try (
          Connection con
          = Conexion.conectar(); PreparedStatement ps
          = con.prepareStatement(sql); ResultSet rs
          = ps.executeQuery()) {

            while (rs.next()) {

                Prestamo p
                  = new Prestamo();

                p.setId(
                  rs.getInt("id")
                );

                p.setClienteCedula(
                  rs.getString("cliente_cedula")
                );

                p.setLibroIsbn(
                  rs.getString("libro_isbn")
                );

                p.setUsuarioCedula(
                  rs.getString("usuario_cedula")
                );

                p.setFechaPrestamo(
                  rs.getString("fecha_prestamo")
                );

                p.setFechaLimite(
                  rs.getString("fecha_limite")
                );

                p.setFechaDevolucion(
                  rs.getString("fecha_devolucion")
                );

                p.setEstado(
                  rs.getString("estado")
                );

                lista.add(p);
            }

        } catch (SQLException e) {

            System.out.println(
              "Error listar préstamos: "
              + e.getMessage()
            );
        }

        return lista;
    }

    // =====================================
    // BUSCAR PRESTAMO POR ID
    // =====================================
    public Prestamo buscar(int id) {

        String sql = """
            SELECT *
            FROM prestamos
            WHERE id = ?
            """;

        try (
          Connection con
          = Conexion.conectar(); PreparedStatement ps
          = con.prepareStatement(sql)) {

            ps.setInt(
              1,
              id
            );

            ResultSet rs
              = ps.executeQuery();

            if (rs.next()) {

                Prestamo p
                  = new Prestamo();

                p.setId(
                  rs.getInt("id")
                );

                p.setClienteCedula(
                  rs.getString("cliente_cedula")
                );

                p.setLibroIsbn(
                  rs.getString("libro_isbn")
                );

                p.setUsuarioCedula(
                  rs.getString("usuario_cedula")
                );

                p.setFechaPrestamo(
                  rs.getString("fecha_prestamo")
                );

                p.setFechaLimite(
                  rs.getString("fecha_limite")
                );

                p.setFechaDevolucion(
                  rs.getString("fecha_devolucion")
                );

                p.setEstado(
                  rs.getString("estado")
                );

                return p;
            }

        } catch (SQLException e) {

            System.out.println(
              "Error buscar préstamo: "
              + e.getMessage()
            );
        }

        return null;
    }

    // =====================================
    // DEVOLVER LIBRO
    // Cambia estado a DEVUELTO
    // Aumenta disponibles en 1
    // =====================================
    public boolean devolver(
      int id,
      String fechaDevolucion) {

        Connection con = null;

        try {

            con = Conexion.conectar();
            con.setAutoCommit(false);

            // =====================================
            // 1. BUSCAR PRESTAMO
            // =====================================
            String sqlBuscar = """
                SELECT libro_isbn
                FROM prestamos
                WHERE id = ?
                AND estado = 'PRESTADO'
                """;

            PreparedStatement psBuscar
              = con.prepareStatement(sqlBuscar);

            psBuscar.setInt(
              1,
              id
            );

            ResultSet rs
              = psBuscar.executeQuery();

            if (!rs.next()) {

                throw new Exception(
                  "El préstamo no existe o ya fue devuelto."
                );
            }

            String isbn
              = rs.getString("libro_isbn");

            // =====================================
            // 2. ACTUALIZAR PRESTAMO
            // =====================================
            String sqlPrestamo = """
                UPDATE prestamos
                SET fecha_devolucion = ?,
                    estado = 'DEVUELTO'
                WHERE id = ?
                AND estado = 'PRESTADO'
                """;

            PreparedStatement psPrestamo
              = con.prepareStatement(sqlPrestamo);

            psPrestamo.setString(
              1,
              fechaDevolucion
            );

            psPrestamo.setInt(
              2,
              id
            );

            int resultado
              = psPrestamo.executeUpdate();

            if (resultado == 0) {

                throw new Exception(
                  "No se pudo actualizar el préstamo."
                );
            }

            // =====================================
            // 3. DEVOLVER DISPONIBILIDAD
            // =====================================
            String sqlInventario = """
                UPDATE inventario
                SET disponibles = disponibles + 1
                WHERE libro_isbn = ?
                """;

            PreparedStatement psInventario
              = con.prepareStatement(sqlInventario);

            psInventario.setString(
              1,
              isbn
            );

            int resultadoInventario
              = psInventario.executeUpdate();

            if (resultadoInventario == 0) {

                throw new Exception(
                  "No existe inventario para este libro."
                );
            }

            // =====================================
            // 4. CONFIRMAR
            // =====================================
            con.commit();

            return true;

        } catch (Exception e) {

            // =====================================
            // DESHACER CAMBIOS
            // =====================================
            try {

                if (con != null) {
                    con.rollback();
                }

            } catch (SQLException ex) {
            }

            System.out.println(
              "Error devolver libro: "
              + e.getMessage()
            );

            return false;

        } finally {

            try {

                if (con != null) {

                    con.setAutoCommit(true);
                    con.close();
                }

            } catch (SQLException e) {
            }
        }
    }

    // =====================================
    // ELIMINAR PRESTAMO
    // =====================================
    public boolean eliminar(int id) {

        String sql = """
            DELETE FROM prestamos
            WHERE id = ?
            """;

        try (
          Connection con
          = Conexion.conectar(); PreparedStatement ps
          = con.prepareStatement(sql)) {

            ps.setInt(
              1,
              id
            );

            int resultado
              = ps.executeUpdate();

            return resultado > 0;

        } catch (SQLException e) {

            System.out.println(
              "Error eliminar préstamo: "
              + e.getMessage()
            );

            return false;
        }
    }
}
