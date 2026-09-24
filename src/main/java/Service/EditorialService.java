package Service;

import Datos.EditorialDAO;
import Model.Editorial;
import java.util.List;

public class EditorialService {

    private final EditorialDAO editorialDAO;

    public EditorialService() {
        this.editorialDAO = new EditorialDAO();
    }

    // =========================================================
    // REGISTRAR EDITORIAL
    // =========================================================
    public void registrarEditorial(Editorial editorial) {

        if (editorial == null) {
            throw new IllegalArgumentException(
                "El objeto editorial no puede ser nulo."
            );
        }

        if (editorial.getNombre() == null
                || editorial.getNombre().trim().isEmpty()) {

            throw new IllegalArgumentException(
                "El nombre de la editorial es obligatorio."
            );
        }

        editorialDAO.guardar(editorial);
    }

    // =========================================================
    // LISTAR EDITORIALES
    // =========================================================
    public List<Editorial> listarEditoriales() {

        return editorialDAO.listar();
    }

    // =========================================================
    // BUSCAR EDITORIAL POR ID
    // =========================================================
    public Editorial buscarEditorial(int id) {

        if (id <= 0) {
            throw new IllegalArgumentException(
                "El ID de la editorial debe ser mayor a cero."
            );
        }

        Editorial editorial = editorialDAO.buscar(id);

        if (editorial == null) {
            throw new IllegalArgumentException(
                "No se encontró ninguna editorial con el ID: " + id
            );
        }

        return editorial;
    }

    // =========================================================
    // FILTRAR EDITORIALES POR NOMBRE
    // =========================================================
    public List<Editorial> filtrarEditoriales(String nombre) {

        if (nombre == null || nombre.trim().isEmpty()) {
            return editorialDAO.listar();
        }

        return editorialDAO.filtrarPorNombre(
            nombre.trim()
        );
    }

    // =========================================================
    // ELIMINAR EDITORIAL
    // =========================================================
    public boolean eliminarEditorial(int id) {

        if (id <= 0) {
            throw new IllegalArgumentException(
                "El ID de la editorial debe ser mayor a cero."
            );
        }

        return editorialDAO.eliminar(id);
    }

    // =========================================================
    // ACTUALIZAR EDITORIAL
    // =========================================================
    public boolean actualizarEditorial(Editorial editorial) {

        if (editorial == null || editorial.getId() <= 0) {
            throw new IllegalArgumentException(
                "ID de editorial inválido para actualizar."
            );
        }

        if (editorial.getNombre() == null
                || editorial.getNombre().trim().isEmpty()) {

            throw new IllegalArgumentException(
                "El nombre de la editorial es obligatorio para actualizar."
            );
        }

        return editorialDAO.actualizar(editorial);
    }
}
