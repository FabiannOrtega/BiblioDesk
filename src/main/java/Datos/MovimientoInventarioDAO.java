package Datos;

import Model.MovimientoInventario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class MovimientoInventarioDAO {

    // =====================================
    // REGISTRAR MOVIMIENTO
    // Entrada / Salida
    // Actualiza inventario
    // Guarda historial
    // =====================================
    public boolean registrarMovimiento(
      MovimientoInventario movimiento) {

        Connection con = null;

        try {

            con = Conexion.conectar();
            con.setAutoCommit(false);

            // =====================================
            // BUSCAR INVENTARIO
            // =====================================
            String sqlBuscar = """
                SELECT existencias, disponibles
                FROM inventario
                WHERE libro_isbn = ?
                """;
            PreparedStatement psBuscar
              = con.prepareStatement(sqlBuscar);
            psBuscar.setString(
              1,
              movimiento.getLibroIsbn()
            );

            ResultSet rs = psBuscar.executeQuery();

            int existencias;
            int disponibles;

            // =====================================
            // INVENTARIO NO EXISTE
            // =====================================
            if (!rs.next()) {

                // Solo se puede crear inventario
                // mediante una entrada.
                if (movimiento.getTipo().equals("Entrada")) {

                    existencias
                      = movimiento.getCantidad();

                    disponibles
                      = movimiento.getCantidad();

                    String sqlInsert = """
                        INSERT INTO inventario
                        (
                            libro_isbn,
                            existencias,
                            disponibles
                        )
                        VALUES (?,?,?)
                        """;

                    PreparedStatement psInsert
                      = con.prepareStatement(sqlInsert);

                    psInsert.setString(
                      1,
                      movimiento.getLibroIsbn()
                    );

                    psInsert.setInt(
                      2,
                      existencias
                    );

                    psInsert.setInt(
                      3,
                      disponibles
                    );

                    psInsert.executeUpdate();

                } else {

                    throw new Exception(
                      "No existe inventario para realizar una salida."
                    );
                }

            } else {

                // =====================================
                // INVENTARIO EXISTENTE
                // =====================================
                existencias
                  = rs.getInt("existencias");

                disponibles
                  = rs.getInt("disponibles");

                if (movimiento.getTipo().equals("Entrada")) {

                    existencias
                      += movimiento.getCantidad();

                    disponibles
                      += movimiento.getCantidad();

                } else {

                    if (disponibles
                      < movimiento.getCantidad()) {

                        throw new Exception(
                          "No hay suficientes ejemplares disponibles."
                        );
                    }

                    disponibles
                      -= movimiento.getCantidad();
                }

                // =====================================
                // ACTUALIZAR INVENTARIO
                // =====================================
                String sqlUpdate = """
                    UPDATE inventario
                    SET existencias = ?,
                        disponibles = ?
                    WHERE libro_isbn = ?
                    """;

                PreparedStatement psUpdate
                  = con.prepareStatement(sqlUpdate);

                psUpdate.setInt(
                  1,
                  existencias
                );

                psUpdate.setInt(
                  2,
                  disponibles
                );

                psUpdate.setString(
                  3,
                  movimiento.getLibroIsbn()
                );

                psUpdate.executeUpdate();
            }

            // =====================================
            // GUARDAR MOVIMIENTO HISTÓRICO
            // =====================================
            String sqlMovimiento = """
                INSERT INTO movimientos_inventario
                (
                    libro_isbn,
                    tipo,
                    cantidad,
                    fecha,
                    motivo
                )
                VALUES (?,?,?,?,?)
                """;

            PreparedStatement psMov
              = con.prepareStatement(sqlMovimiento);

            psMov.setString(
              1,
              movimiento.getLibroIsbn()
            );

            psMov.setString(
              2,
              movimiento.getTipo()
            );

            psMov.setInt(
              3,
              movimiento.getCantidad()
            );

            psMov.setString(
              4,
              movimiento.getFecha()
            );

            psMov.setString(
              5,
              movimiento.getMotivo()
            );

            psMov.executeUpdate();
            con.commit();

            return true;

        } catch (Exception e) {

            try {

                if (con != null) {
                    con.rollback();
                }

            } catch (Exception ex) {

            }

            System.out.println(
              e.getMessage()
            );

            return false;
        }
    }

    public List<MovimientoInventario> listarMovimientos() {

        List<MovimientoInventario> lista
          = new ArrayList<>();

        String sql = """
            SELECT *
            FROM movimientos_inventario
            ORDER BY id DESC
            """;

        try (
          Connection con
          = Conexion.conectar(); PreparedStatement ps
          = con.prepareStatement(sql); ResultSet rs
          = ps.executeQuery()) {

            while (rs.next()) {

                MovimientoInventario m
                  = new MovimientoInventario();

                m.setId(
                  rs.getInt("id")
                );

                m.setLibroIsbn(
                  rs.getString("libro_isbn")
                );

                m.setTipo(
                  rs.getString("tipo")
                );

                m.setCantidad(
                  rs.getInt("cantidad")
                );

                m.setFecha(
                  rs.getString("fecha")
                );

                m.setMotivo(
                  rs.getString("motivo")
                );

                lista.add(m);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return lista;
    }

    public List<MovimientoInventario> buscarPorLibro(
      String isbn) {

        List<MovimientoInventario> lista
          = new ArrayList<>();

        String sql = """
            SELECT *
            FROM movimientos_inventario
            WHERE libro_isbn = ?
            ORDER BY id DESC
            """;
        try (
          Connection con
          = Conexion.conectar(); PreparedStatement ps
          = con.prepareStatement(sql)) {

            ps.setString(
              1,
              isbn
            );

            ResultSet rs
              = ps.executeQuery();

            while (rs.next()) {

                MovimientoInventario m
                  = new MovimientoInventario();

                m.setId(
                  rs.getInt("id")
                );

                m.setLibroIsbn(
                  rs.getString("libro_isbn")
                );

                m.setTipo(
                  rs.getString("tipo")
                );

                m.setCantidad(
                  rs.getInt("cantidad")
                );

                m.setFecha(
                  rs.getString("fecha")
                );

                m.setMotivo(
                  rs.getString("motivo")
                );

                lista.add(m);
            }
        } catch (Exception e) {

            e.printStackTrace();
        }
        return lista;
    }
    
    // =====================================
    // BUSCAR MOVIMIENTOS POR ISBN
    // =====================================

    public List<MovimientoInventario> buscarPorIsbn(String isbn) {

        List<MovimientoInventario> lista = new ArrayList<>();

        String sql = """
        SELECT *
        FROM movimientos_inventario
        WHERE libro_isbn LIKE ?
        ORDER BY id DESC
        """;

        try (
          Connection con = Conexion.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "%" + isbn.trim() + "%");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                MovimientoInventario m = new MovimientoInventario();

                m.setId(rs.getInt("id"));
                m.setLibroIsbn(rs.getString("libro_isbn"));
                m.setTipo(rs.getString("tipo"));
                m.setCantidad(rs.getInt("cantidad"));
                m.setFecha(rs.getString("fecha"));
                m.setMotivo(rs.getString("motivo"));

                lista.add(m);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }

    // =====================================
    // BUSCAR MOVIMIENTOS POR TIPO
    // Entrada / Salida
    // =====================================
    public List<MovimientoInventario> buscarPorTipo(String tipo) {

        List<MovimientoInventario> lista = new ArrayList<>();

        String sql = """
        SELECT *
        FROM movimientos_inventario
        WHERE tipo = ?
        ORDER BY id DESC
        """;

        try (
          Connection con = Conexion.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, tipo);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                MovimientoInventario m = new MovimientoInventario();

                m.setId(rs.getInt("id"));
                m.setLibroIsbn(rs.getString("libro_isbn"));
                m.setTipo(rs.getString("tipo"));
                m.setCantidad(rs.getInt("cantidad"));
                m.setFecha(rs.getString("fecha"));
                m.setMotivo(rs.getString("motivo"));

                lista.add(m);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }

    // =====================================
    // BUSCAR MOVIMIENTOS POR NOMBRE DEL LIBRO
    // =====================================
    public List<MovimientoInventario> buscarPorNombre(String nombre) {

        List<MovimientoInventario> lista = new ArrayList<>();

        String sql = """
        SELECT mi.*
        FROM movimientos_inventario mi
        INNER JOIN libros l
            ON mi.libro_isbn = l.isbn
        WHERE l.titulo LIKE ?
        ORDER BY mi.id DESC
        """;

        try (
          Connection con = Conexion.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "%" + nombre.trim() + "%");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                MovimientoInventario m = new MovimientoInventario();

                m.setId(rs.getInt("id"));
                m.setLibroIsbn(rs.getString("libro_isbn"));
                m.setTipo(rs.getString("tipo"));
                m.setCantidad(rs.getInt("cantidad"));
                m.setFecha(rs.getString("fecha"));
                m.setMotivo(rs.getString("motivo"));

                lista.add(m);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }

    // =====================================
    // BUSCAR MOVIMIENTOS POR FECHA
    // =====================================
    public List<MovimientoInventario> buscarPorFecha(String fecha) {

        List<MovimientoInventario> lista = new ArrayList<>();

        String sql = """
        SELECT *
        FROM movimientos_inventario
        WHERE fecha = ?
        ORDER BY id DESC
        """;

        try (
          Connection con = Conexion.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, fecha);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                MovimientoInventario m = new MovimientoInventario();

                m.setId(rs.getInt("id"));
                m.setLibroIsbn(rs.getString("libro_isbn"));
                m.setTipo(rs.getString("tipo"));
                m.setCantidad(rs.getInt("cantidad"));
                m.setFecha(rs.getString("fecha"));
                m.setMotivo(rs.getString("motivo"));

                lista.add(m);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }
}
