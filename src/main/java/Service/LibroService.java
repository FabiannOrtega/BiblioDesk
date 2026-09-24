package Service;

import Datos.LibroDAO;
import Model.Libro;
import java.util.List;

public class LibroService {

    private final LibroDAO libroDAO;

    public LibroService() {
        this.libroDAO = new LibroDAO();
    }

    // =========================================================
    // REGISTRAR LIBRO
    // =========================================================
    public boolean registrarLibro(Libro libro) {

        if (libro == null) {
            throw new IllegalArgumentException(
              "Los datos del libro son obligatorios."
            );
        }

        validarLibro(libro);

        return libroDAO.guardar(libro);
    }

    // =========================================================
    // LISTAR LIBROS
    // =========================================================
    public List<Libro> listarLibros() {

        return libroDAO.listar();
    }

    // =========================================================
    // BUSCAR LIBRO POR ISBN
    // =========================================================
    public Libro buscarLibro(String isbn) {

        if (isbn == null || isbn.trim().isEmpty()) {
            throw new IllegalArgumentException(
              "El ISBN es obligatorio."
            );
        }

        return libroDAO.buscar(isbn.trim());
    }

    // =========================================================
    // FILTRAR LIBROS POR ISBN Y/O TÍTULO
    // =========================================================
    public List<Libro> filtrarLibros(String isbn, String titulo) {

        boolean isbnVacio
          = isbn == null || isbn.trim().isEmpty();

        boolean tituloVacio
          = titulo == null || titulo.trim().isEmpty();

        // Si no se escribió ningún filtro,
        // devuelve todos los libros.
        if (isbnVacio && tituloVacio) {
            return libroDAO.listar();
        }

        // Filtrar solamente por ISBN
        if (!isbnVacio && tituloVacio) {
            return libroDAO.filtrarPorIsbn(
              isbn.trim()
            );
        }

        // Filtrar solamente por título
        if (isbnVacio && !tituloVacio) {
            return libroDAO.filtrarPorTitulo(
              titulo.trim()
            );
        }

        // Filtrar por ISBN y título
        return libroDAO.filtrar(
          isbn.trim(),
          titulo.trim()
        );
    }

    // =========================================================
    // FILTRAR POR ISBN
    // =========================================================
    public List<Libro> filtrarPorIsbn(String isbn) {

        if (isbn == null || isbn.trim().isEmpty()) {
            return libroDAO.listar();
        }

        return libroDAO.filtrarPorIsbn(
          isbn.trim()
        );
    }

    // =========================================================
    // FILTRAR POR TÍTULO
    // =========================================================
    public List<Libro> filtrarPorTitulo(String titulo) {

        if (titulo == null || titulo.trim().isEmpty()) {
            return libroDAO.listar();
        }

        return libroDAO.filtrarPorTitulo(
          titulo.trim()
        );
    }

    // =========================================================
    // ACTUALIZAR LIBRO
    // =========================================================
    public boolean actualizarLibro(Libro libro) {

        if (libro == null) {
            throw new IllegalArgumentException(
              "Los datos del libro son obligatorios."
            );
        }

        validarLibro(libro);

        return libroDAO.actualizar(libro);
    }

    // =========================================================
    // ELIMINAR LIBRO
    // =========================================================
    public boolean eliminarLibro(String isbn) {

        if (isbn == null || isbn.trim().isEmpty()) {
            throw new IllegalArgumentException(
              "El ISBN es obligatorio."
            );
        }

        return libroDAO.eliminar(
          isbn.trim()
        );
    }

    // =========================================================
    // VALIDAR LIBRO
    // =========================================================
    private void validarLibro(Libro libro) {

        // ISBN
        if (libro.getIsbn() == null
          || libro.getIsbn().trim().isEmpty()) {

            throw new IllegalArgumentException(
              "El ISBN del libro es obligatorio."
            );
        }

        // TÍTULO
        if (libro.getTitulo() == null
          || libro.getTitulo().trim().isEmpty()) {

            throw new IllegalArgumentException(
              "El título del libro es obligatorio."
            );
        }

        // AUTOR
        if (libro.getAutorId() <= 0) {

            throw new IllegalArgumentException(
              "Debe seleccionar un autor."
            );
        }

        // EDITORIAL
        if (libro.getEditorialId() <= 0) {

            throw new IllegalArgumentException(
              "Debe seleccionar una editorial."
            );
        }

        // CATEGORÍA
        if (libro.getCategoriaId() <= 0) {

            throw new IllegalArgumentException(
              "Debe seleccionar una categoría."
            );
        }

        // PÁGINAS
        if (libro.getPaginas() <= 0) {

            throw new IllegalArgumentException(
              "La cantidad de páginas debe ser mayor que 0."
            );
        }

        // AÑO
        if (libro.getAnioPublicacion() <= 0) {

            throw new IllegalArgumentException(
              "El año de publicación debe ser válido."
            );
        }

        // IDIOMA
        if (libro.getIdioma() == null
          || libro.getIdioma().trim().isEmpty()) {

            throw new IllegalArgumentException(
              "El idioma del libro es obligatorio."
            );
        }

        // UBICACIÓN
        if (libro.getUbicacion() == null
          || libro.getUbicacion().trim().isEmpty()) {

            throw new IllegalArgumentException(
              "La ubicación del libro es obligatoria."
            );
        }
    }
    // =========================================================
// GENERAR CSV DE LIBROS
// =========================================================

    public String generarCsvLibros() {

        StringBuilder csv = new StringBuilder();

        // BOM para que Excel reconozca UTF-8
        csv.append("\uFEFF");

        // Encabezados
        csv.append("ISBN;");
        csv.append("Título;");
        csv.append("Autor ID;");
        csv.append("Editorial ID;");
        csv.append("Categoría ID;");
        csv.append("Páginas;");
        csv.append("Año publicación;");
        csv.append("Idioma;");
        csv.append("Ubicación");
        csv.append("\n");

        List<Libro> libros = libroDAO.listar();

        for (Libro libro : libros) {

            csv.append(escaparCSV(libro.getIsbn())).append(";");
            csv.append(escaparCSV(libro.getTitulo())).append(";");
            csv.append(escaparCSV(libro.getAutorId())).append(";");
            csv.append(escaparCSV(libro.getEditorialId())).append(";");
            csv.append(escaparCSV(libro.getCategoriaId())).append(";");
            csv.append(escaparCSV(libro.getPaginas())).append(";");
            csv.append(escaparCSV(libro.getAnioPublicacion())).append(";");
            csv.append(escaparCSV(libro.getIdioma())).append(";");
            csv.append(escaparCSV(libro.getUbicacion())).append("\n");
        }

        return csv.toString();
    }

// =========================================================
// ESCAPAR VALORES CSV
// =========================================================
    private String escaparCSV(Object valor) {

        if (valor == null) {
            return "";
        }

        String texto = valor.toString();

        texto = texto.replace("\"", "\"\"");

        return "\"" + texto + "\"";
    }
}
