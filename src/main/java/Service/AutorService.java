package Service;
import Datos.AutorDAO;
import Model.Autor;
import java.util.List;

public class AutorService {

    private final AutorDAO autorDAO;

    public AutorService() {
        this.autorDAO = new AutorDAO();
    }

    // =========================================================
    // REGISTRAR AUTOR
    // =========================================================
    public boolean registrarAutor(Autor autor) {

        if (autor == null) {
            throw new IllegalArgumentException(
                "Los datos del autor son obligatorios."
            );
        }

        if (autor.getNombre() == null
                || autor.getNombre().trim().isEmpty()) {

            throw new IllegalArgumentException(
                "El nombre del autor es obligatorio."
            );
        }

        return autorDAO.guardar(autor);
    }

    // =========================================================
    // LISTAR AUTORES
    // =========================================================
    public List<Autor> listarAutores() {
        return autorDAO.listar();
    }

    // =========================================================
    // BUSCAR AUTOR POR ID
    // =========================================================
    public Autor buscarAutor(int id) {

        if (id <= 0) {
            throw new IllegalArgumentException(
                "El ID del autor debe ser mayor a cero."
            );
        }

        Autor autor = autorDAO.buscar(id);

        if (autor == null) {
            throw new IllegalArgumentException(
                "No se encontró ningún autor con el ID: " + id
            );
        }

        return autor;
    }

    // =========================================================
    // FILTRAR AUTORES POR NOMBRE
    // =========================================================
    public List<Autor> filtrarPorNombre(String nombre) {

        if (nombre == null || nombre.trim().isEmpty()) {
            return autorDAO.listar();
        }

        return autorDAO.filtrarPorNombre(
            nombre.trim()
        );
    }

    // =========================================================
    // ELIMINAR AUTOR
    // =========================================================
    public boolean eliminarAutor(int id) {

        if (id <= 0) {
            throw new IllegalArgumentException(
                "El ID del autor debe ser mayor a cero."
            );
        }

        return autorDAO.eliminar(id);
    }

    // =========================================================
    // ACTUALIZAR AUTOR
    // =========================================================
    public boolean actualizarAutor(Autor autor) {

        if (autor == null || autor.getId() <= 0) {
            throw new IllegalArgumentException(
                "ID de autor inválido para actualizar."
            );
        }

        if (autor.getNombre() == null
                || autor.getNombre().trim().isEmpty()) {

            throw new IllegalArgumentException(
                "El nombre del autor es obligatorio para actualizar."
            );
        }

        return autorDAO.actualizar(autor);
    }
}
