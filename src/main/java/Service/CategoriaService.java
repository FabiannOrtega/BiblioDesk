package Service;

import Datos.CategoriaDAO;
import Model.Categoria;
import java.util.List;

public class CategoriaService {

    private final CategoriaDAO categoriaDAO;

    public CategoriaService() {
        this.categoriaDAO = new CategoriaDAO();
    }

    // =========================================================
    // REGISTRAR CATEGORÍA
    // =========================================================
    public boolean registrarCategoria(Categoria categoria) {

        if (categoria == null) {
            throw new IllegalArgumentException(
                "Los datos de categoría son obligatorios."
            );
        }

        if (categoria.getNombre() == null
                || categoria.getNombre().trim().isEmpty()) {

            throw new IllegalArgumentException(
                "El nombre de la categoría es obligatorio."
            );
        }

        return categoriaDAO.guardar(categoria);
    }


    // =========================================================
    // LISTAR CATEGORÍAS
    // =========================================================
    public List<Categoria> listarCategorias() {

        return categoriaDAO.listar();
    }


    // =========================================================
    // BUSCAR CATEGORÍA POR ID
    // =========================================================
    public Categoria buscarCategoria(int id) {

        if (id <= 0) {
            throw new IllegalArgumentException(
                "El ID de la categoría debe ser mayor a cero."
            );
        }

        Categoria categoria = categoriaDAO.buscar(id);

        if (categoria == null) {
            throw new IllegalArgumentException(
                "No se encontró ninguna categoría con el ID: "
                + id
            );
        }

        return categoria;
    }


    // =========================================================
    // FILTRAR CATEGORÍAS POR NOMBRE
    // =========================================================
    public List<Categoria> filtrarPorNombre(
        String nombre
    ) {

        if (nombre == null || nombre.trim().isEmpty()) {

            return categoriaDAO.listar();
        }

        return categoriaDAO.filtrarPorNombre(
            nombre.trim()
        );
    }


    // =========================================================
    // ELIMINAR CATEGORÍA
    // =========================================================
    public boolean eliminarCategoria(int id) {

        if (id <= 0) {
            throw new IllegalArgumentException(
                "El ID de la categoría debe ser mayor a cero."
            );
        }

        return categoriaDAO.eliminar(id);
    }


    // =========================================================
    // ACTUALIZAR CATEGORÍA
    // =========================================================
    public boolean actualizarCategoria(
        Categoria categoria
    ) {

        if (categoria == null
                || categoria.getId() <= 0) {

            throw new IllegalArgumentException(
                "ID de categoría inválido para actualizar."
            );
        }

        if (categoria.getNombre() == null
                || categoria.getNombre().trim().isEmpty()) {

            throw new IllegalArgumentException(
                "El nombre de la categoría es obligatorio "
                + "para actualizar."
            );
        }

        return categoriaDAO.actualizar(categoria);
    }
}
