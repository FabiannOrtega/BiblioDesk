package Datos;

import Model.Libro;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LibroDAO {

    // =========================================================
    // GUARDAR LIBRO
    // =========================================================
    public boolean guardar(Libro libro) {

        String sqlLibro = """
            INSERT INTO libros
            (isbn, titulo, autor_id, editorial_id, categoria_id,
             anio_publicacion, edicion, idioma, paginas, ubicacion)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
            """;

        String sqlInventario = """
            INSERT INTO inventario
            (libro_isbn, existencias, disponibles)
            VALUES (?, ?, ?)
            """;

        Connection con = null;

        try {

            con = Conexion.conectar();
            con.setAutoCommit(false);

            // -------------------------------------------------
            // GUARDAR LIBRO
            // -------------------------------------------------
            try (PreparedStatement ps =
                    con.prepareStatement(sqlLibro)) {

                ps.setString(1, libro.getIsbn());
                ps.setString(2, libro.getTitulo());
                ps.setInt(3, libro.getAutorId());
                ps.setInt(4, libro.getEditorialId());
                ps.setInt(5, libro.getCategoriaId());
                ps.setInt(6, libro.getAnioPublicacion());
                ps.setString(7, libro.getEdicion());
                ps.setString(8, libro.getIdioma());
                ps.setInt(9, libro.getPaginas());
                ps.setString(10, libro.getUbicacion());

                ps.executeUpdate();
            }

            // -------------------------------------------------
            // CREAR INVENTARIO
            // -------------------------------------------------
            try (PreparedStatement ps =
                    con.prepareStatement(sqlInventario)) {

                ps.setString(1, libro.getIsbn());
                ps.setInt(2, 0);
                ps.setInt(3, 0);

                ps.executeUpdate();
            }

            con.commit();

            return true;

        } catch (SQLException e) {

            try {

                if (con != null) {
                    con.rollback();
                }

            } catch (SQLException ex) {
                // No hacer nada
            }

            throw new RuntimeException(
                "Error al guardar libro: " + e.getMessage(),
                e
            );

        } finally {

            try {

                if (con != null) {
                    con.setAutoCommit(true);
                    con.close();
                }

            } catch (SQLException e) {
                // No hacer nada
            }
        }
    }


    // =========================================================
    // LISTAR LIBROS
    // =========================================================
    public List<Libro> listar() {

        List<Libro> lista = new ArrayList<>();

        String sql = """
            SELECT
                l.isbn,
                l.titulo,
                l.autor_id,

                a.nombre || ' ' ||
                a.primer_apellido || ' ' ||
                a.segundo_apellido AS autor_nombre,

                l.editorial_id,
                l.categoria_id,
                l.anio_publicacion,
                l.edicion,
                l.idioma,
                l.paginas,

                i.existencias,
                i.disponibles,

                l.ubicacion

            FROM libros l

            INNER JOIN autores a
                ON l.autor_id = a.id

            LEFT JOIN inventario i
                ON l.isbn = i.libro_isbn

            ORDER BY l.titulo
            """;

        try (
            Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()
        ) {

            while (rs.next()) {

                Libro libro =
                    crearLibroDesdeResultSet(rs);

                lista.add(libro);
            }

        } catch (SQLException e) {

            throw new RuntimeException(
                "Error al listar libros: "
                + e.getMessage(),
                e
            );
        }

        return lista;
    }


    // =========================================================
    // BUSCAR LIBRO POR ISBN
    // =========================================================
    public Libro buscar(String isbn) {

        String sql = """
            SELECT
                l.isbn,
                l.titulo,
                l.autor_id,

                a.nombre || ' ' ||
                a.primer_apellido || ' ' ||
                a.segundo_apellido AS autor_nombre,

                l.editorial_id,
                l.categoria_id,
                l.anio_publicacion,
                l.edicion,
                l.idioma,
                l.paginas,

                i.existencias,
                i.disponibles,

                l.ubicacion

            FROM libros l

            INNER JOIN autores a
                ON l.autor_id = a.id

            LEFT JOIN inventario i
                ON l.isbn = i.libro_isbn

            WHERE l.isbn = ?
            """;

        try (
            Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, isbn);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    return crearLibroDesdeResultSet(rs);
                }
            }

        } catch (SQLException e) {

            throw new RuntimeException(
                "Error al buscar libro: "
                + e.getMessage(),
                e
            );
        }

        return null;
    }


    // =========================================================
    // FILTRAR POR ISBN
    // =========================================================
    public List<Libro> filtrarPorIsbn(String isbn) {

        List<Libro> lista = new ArrayList<>();

        String sql = """
            SELECT
                l.isbn,
                l.titulo,
                l.autor_id,

                a.nombre || ' ' ||
                a.primer_apellido || ' ' ||
                a.segundo_apellido AS autor_nombre,

                l.editorial_id,
                l.categoria_id,
                l.anio_publicacion,
                l.edicion,
                l.idioma,
                l.paginas,

                i.existencias,
                i.disponibles,

                l.ubicacion

            FROM libros l

            INNER JOIN autores a
                ON l.autor_id = a.id

            LEFT JOIN inventario i
                ON l.isbn = i.libro_isbn

            WHERE l.isbn LIKE ?

            ORDER BY l.titulo
            """;

        try (
            Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(
                1,
                "%" + isbn + "%"
            );

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Libro libro =
                        crearLibroDesdeResultSet(rs);

                    lista.add(libro);
                }
            }

        } catch (SQLException e) {

            throw new RuntimeException(
                "Error al filtrar libros por ISBN: "
                + e.getMessage(),
                e
            );
        }

        return lista;
    }


    // =========================================================
    // FILTRAR POR TÍTULO
    // =========================================================
    public List<Libro> filtrarPorTitulo(String titulo) {

        List<Libro> lista = new ArrayList<>();

        String sql = """
            SELECT
                l.isbn,
                l.titulo,
                l.autor_id,

                a.nombre || ' ' ||
                a.primer_apellido || ' ' ||
                a.segundo_apellido AS autor_nombre,

                l.editorial_id,
                l.categoria_id,
                l.anio_publicacion,
                l.edicion,
                l.idioma,
                l.paginas,

                i.existencias,
                i.disponibles,

                l.ubicacion

            FROM libros l

            INNER JOIN autores a
                ON l.autor_id = a.id

            LEFT JOIN inventario i
                ON l.isbn = i.libro_isbn

            WHERE l.titulo LIKE ?

            ORDER BY l.titulo
            """;

        try (
            Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(
                1,
                "%" + titulo + "%"
            );

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Libro libro =
                        crearLibroDesdeResultSet(rs);

                    lista.add(libro);
                }
            }

        } catch (SQLException e) {

            throw new RuntimeException(
                "Error al filtrar libros por título: "
                + e.getMessage(),
                e
            );
        }

        return lista;
    }


    // =========================================================
    // FILTRAR POR ISBN Y TÍTULO
    // =========================================================
    public List<Libro> filtrar(
        String isbn,
        String titulo
    ) {

        List<Libro> lista = new ArrayList<>();

        String sql = """
            SELECT
                l.isbn,
                l.titulo,
                l.autor_id,

                a.nombre || ' ' ||
                a.primer_apellido || ' ' ||
                a.segundo_apellido AS autor_nombre,

                l.editorial_id,
                l.categoria_id,
                l.anio_publicacion,
                l.edicion,
                l.idioma,
                l.paginas,

                i.existencias,
                i.disponibles,

                l.ubicacion

            FROM libros l

            INNER JOIN autores a
                ON l.autor_id = a.id

            LEFT JOIN inventario i
                ON l.isbn = i.libro_isbn

            WHERE l.isbn LIKE ?
              AND l.titulo LIKE ?

            ORDER BY l.titulo
            """;

        try (
            Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(
                1,
                "%" + isbn + "%"
            );

            ps.setString(
                2,
                "%" + titulo + "%"
            );

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Libro libro =
                        crearLibroDesdeResultSet(rs);

                    lista.add(libro);
                }
            }

        } catch (SQLException e) {

            throw new RuntimeException(
                "Error al filtrar libros: "
                + e.getMessage(),
                e
            );
        }

        return lista;
    }


    // =========================================================
    // ACTUALIZAR LIBRO
    // =========================================================
    public boolean actualizar(Libro libro) {

        String sql = """
            UPDATE libros SET
                titulo = ?,
                autor_id = ?,
                editorial_id = ?,
                categoria_id = ?,
                anio_publicacion = ?,
                edicion = ?,
                idioma = ?,
                paginas = ?,
                ubicacion = ?
            WHERE isbn = ?
            """;

        try (
            Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(
                1,
                libro.getTitulo()
            );

            ps.setInt(
                2,
                libro.getAutorId()
            );

            ps.setInt(
                3,
                libro.getEditorialId()
            );

            ps.setInt(
                4,
                libro.getCategoriaId()
            );

            ps.setInt(
                5,
                libro.getAnioPublicacion()
            );

            ps.setString(
                6,
                libro.getEdicion()
            );

            ps.setString(
                7,
                libro.getIdioma()
            );

            ps.setInt(
                8,
                libro.getPaginas()
            );

            ps.setString(
                9,
                libro.getUbicacion()
            );

            ps.setString(
                10,
                libro.getIsbn()
            );

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {

            throw new RuntimeException(
                "Error al actualizar libro: "
                + e.getMessage(),
                e
            );
        }
    }


    // =========================================================
    // ELIMINAR LIBRO
    // =========================================================
    public boolean eliminar(String isbn) {

        String sql =
            "DELETE FROM libros WHERE isbn = ?";

        try (
            Connection con = Conexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql)
        ) {

            ps.setString(1, isbn);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {

            throw new RuntimeException(
                "Error al eliminar libro: "
                + e.getMessage(),
                e
            );
        }
    }


    // =========================================================
    // CREAR OBJETO LIBRO DESDE RESULTSET
    // =========================================================
    private Libro crearLibroDesdeResultSet(
        ResultSet rs
    ) throws SQLException {

        Libro libro = new Libro();

        libro.setIsbn(
            rs.getString("isbn")
        );

        libro.setTitulo(
            rs.getString("titulo")
        );

        libro.setAutorId(
            rs.getInt("autor_id")
        );

        libro.setAutorNombre(
            rs.getString("autor_nombre")
        );

        libro.setEditorialId(
            rs.getInt("editorial_id")
        );

        libro.setCategoriaId(
            rs.getInt("categoria_id")
        );

        libro.setAnioPublicacion(
            rs.getInt("anio_publicacion")
        );

        libro.setEdicion(
            rs.getString("edicion")
        );

        libro.setIdioma(
            rs.getString("idioma")
        );

        libro.setPaginas(
            rs.getInt("paginas")
        );

        libro.setExistencias(
            rs.getInt("existencias")
        );

        libro.setDisponibles(
            rs.getInt("disponibles")
        );

        libro.setUbicacion(
            rs.getString("ubicacion")
        );

        return libro;
    }
}
