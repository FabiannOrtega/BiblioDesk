package Datos;

import Model.Inventario;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class InventarioDAO {

    // =====================================
    // LISTAR REPORTE DE INVENTARIO
    // =====================================
    public List<Inventario> listarInventario() {

        List<Inventario> lista
          = new ArrayList<>();

        String sql
          = """
        SELECT 
            l.isbn,
            l.titulo,
            CONCAT(
                a.nombre, ' ',
                a.primer_apellido, ' ',
                a.segundo_apellido
            ) AS autor,

            i.existencias,
            i.disponibles,

            (i.existencias - i.disponibles)
            AS prestados
        FROM inventario i

        INNER JOIN libros l
        ON i.libro_isbn = l.isbn

        INNER JOIN autores a
        ON l.autor_id = a.id

        ORDER BY l.titulo
        """;

        try (
          Connection con = Conexion.conectar(); PreparedStatement ps
          = con.prepareStatement(sql); ResultSet rs
          = ps.executeQuery();) {

            while (rs.next()) {

                Inventario inv
                  = new Inventario();
                inv.setIsbn(
                  rs.getString("isbn")
                );

                inv.setTitulo(
                  rs.getString("titulo")
                );

                inv.setAutor(
                  rs.getString("autor")
                );

                inv.setExistencias(
                  rs.getInt("existencias")
                );

                inv.setDisponibles(
                  rs.getInt("disponibles")
                );

                inv.setPrestados(
                  rs.getInt("prestados")
                );

                lista.add(inv);
            }
        } catch (Exception e) {

            System.out.println(
              "Error listar inventario: "
              + e.getMessage()
            );
        }
        return lista;
    }

    // =====================================
    // FILTRAR INVENTARIO POR ISBN O NOMBRE
    // =====================================
    public List<Inventario> filtrarInventario(String isbn, String nombre) {

        List<Inventario> lista = new ArrayList<>();

        String sql;

        // Filtrar solamente por ISBN
        if (isbn != null && !isbn.trim().isEmpty()) {

            sql = """
            SELECT 
                l.isbn,
                l.titulo,

                CONCAT(
                    a.nombre, ' ',
                    a.primer_apellido, ' ',
                    a.segundo_apellido
                ) AS autor,

                i.existencias,
                i.disponibles,

                (i.existencias - i.disponibles) AS prestados

            FROM inventario i

            INNER JOIN libros l
                ON i.libro_isbn = l.isbn

            INNER JOIN autores a
                ON l.autor_id = a.id

            WHERE l.isbn LIKE ?

            ORDER BY l.titulo
            """;

            try (
              Connection con = Conexion.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, "%" + isbn.trim() + "%");

                try (ResultSet rs = ps.executeQuery()) {

                    while (rs.next()) {

                        Inventario inv = new Inventario();

                        inv.setIsbn(rs.getString("isbn"));
                        inv.setTitulo(rs.getString("titulo"));
                        inv.setAutor(rs.getString("autor"));
                        inv.setExistencias(rs.getInt("existencias"));
                        inv.setDisponibles(rs.getInt("disponibles"));
                        inv.setPrestados(rs.getInt("prestados"));

                        lista.add(inv);
                    }
                }

            } catch (Exception e) {
                System.out.println(
                  "Error al filtrar por ISBN: "
                  + e.getMessage()
                );
            }

            // Filtrar solamente por nombre
        } else if (nombre != null && !nombre.trim().isEmpty()) {

            sql = """
            SELECT 
                l.isbn,
                l.titulo,

                CONCAT(
                    a.nombre, ' ',
                    a.primer_apellido, ' ',
                    a.segundo_apellido
                ) AS autor,

                i.existencias,
                i.disponibles,

                (i.existencias - i.disponibles) AS prestados

            FROM inventario i

            INNER JOIN libros l
                ON i.libro_isbn = l.isbn

            INNER JOIN autores a
                ON l.autor_id = a.id

            WHERE l.titulo LIKE ?

            ORDER BY l.titulo
            """;

            try (
              Connection con = Conexion.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, "%" + nombre.trim() + "%");

                try (ResultSet rs = ps.executeQuery()) {

                    while (rs.next()) {

                        Inventario inv = new Inventario();

                        inv.setIsbn(rs.getString("isbn"));
                        inv.setTitulo(rs.getString("titulo"));
                        inv.setAutor(rs.getString("autor"));
                        inv.setExistencias(rs.getInt("existencias"));
                        inv.setDisponibles(rs.getInt("disponibles"));
                        inv.setPrestados(rs.getInt("prestados"));

                        lista.add(inv);
                    }
                }

            } catch (Exception e) {
                System.out.println(
                  "Error al filtrar por nombre: "
                  + e.getMessage()
                );
            }
        }

        return lista;
    }

}
