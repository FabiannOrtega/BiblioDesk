package Service;

import Datos.MovimientoInventarioDAO;
import Model.MovimientoInventario;
import java.util.List;

public class MovimientoInventarioService {

    private final MovimientoInventarioDAO movimientoDAO;

    public MovimientoInventarioService() {
        this.movimientoDAO = new MovimientoInventarioDAO();
    }

    // =====================================
    // REGISTRAR MOVIMIENTO
    // =====================================
    public boolean registrarMovimiento(
            MovimientoInventario movimiento) {

        if (movimiento == null) {
            throw new IllegalArgumentException(
                "Los datos del movimiento son obligatorios."
            );
        }

        return movimientoDAO.registrarMovimiento(movimiento);
    }

    // =====================================
    // LISTAR MOVIMIENTOS
    // =====================================
    public List<MovimientoInventario> listarMovimientos() {
        return movimientoDAO.listarMovimientos();
    }

    // =====================================
    // BUSCAR POR ISBN
    // =====================================
    public List<MovimientoInventario> buscarPorIsbn(
            String isbn) {

        if (isbn == null || isbn.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "El ISBN es obligatorio."
            );
        }

        return movimientoDAO.buscarPorIsbn(
            isbn.trim()
        );
    }

    // =====================================
    // BUSCAR POR TIPO
    // =====================================
    public List<MovimientoInventario> buscarPorTipo(
            String tipo) {

        if (tipo == null || tipo.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "El tipo es obligatorio."
            );
        }

        return movimientoDAO.buscarPorTipo(
            tipo.trim()
        );
    }

    // =====================================
    // BUSCAR POR NOMBRE
    // =====================================
    public List<MovimientoInventario> buscarPorNombre(
            String nombre) {

        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "El nombre es obligatorio."
            );
        }

        return movimientoDAO.buscarPorNombre(
            nombre.trim()
        );
    }

    // =====================================
    // BUSCAR POR FECHA
    // =====================================
    public List<MovimientoInventario> buscarPorFecha(
            String fecha) {

        if (fecha == null || fecha.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "La fecha es obligatoria."
            );
        }

        return movimientoDAO.buscarPorFecha(
            fecha.trim()
        );
    }
}
