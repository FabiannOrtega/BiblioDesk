package Service;
import Datos.PrestamoDAO;
import Datos.LibroDAO;
import Datos.ClienteDAO;
import Model.Prestamo;
import Model.Libro;
import Model.Cliente;
import java.util.List;

public class PrestamoService {

    private final PrestamoDAO prestamoDAO;
    private final LibroDAO libroDAO;
    private final ClienteDAO clienteDAO;
    private final MultaService multaService;

    public PrestamoService() {

        this.prestamoDAO = new PrestamoDAO();
        this.libroDAO = new LibroDAO();
        this.clienteDAO = new ClienteDAO();
        this.multaService = new MultaService();
    }

    // ==========================================
    // REGISTRAR PRESTAMO
    // ==========================================
    public boolean registrarPrestamo(
      Prestamo prestamo) throws Exception {

        if (prestamo == null) {

            throw new IllegalArgumentException(
              "Los datos del préstamo son inválidos."
            );
        }

        // ==========================================
        // 1. VERIFICAR CLIENTE
        // ==========================================
        Cliente cliente = clienteDAO.buscar(
          prestamo.getClienteCedula()
        );

        if (cliente == null) {

            throw new IllegalArgumentException(
              "El cliente no existe."
            );
        }

        // ==========================================
        // 2. VERIFICAR SI EL CLIENTE ESTÁ MOROSO
        // ==========================================
        if (multaService.tieneMultasPendientes(
          prestamo.getClienteCedula())) {

            throw new IllegalArgumentException(
              "El cliente está moroso. "
              + "Debe pagar las multas pendientes "
              + "antes de solicitar otro préstamo."
            );
        }

        // ==========================================
        // 3. VERIFICAR LIBRO
        // ==========================================
        Libro libro = libroDAO.buscar(
          prestamo.getLibroIsbn()
        );

        if (libro == null) {

            throw new IllegalArgumentException(
              "El libro no existe."
            );
        }

        // ==========================================
        // 4. VERIFICAR STOCK
        // ==========================================
        if (libro.getDisponibles() <= 0) {

            throw new IllegalArgumentException(
              "No hay stock suficiente de este libro."
            );
        }

        // ==========================================
        // 5. REGISTRAR PRESTAMO
        // ==========================================
        return prestamoDAO.guardar(prestamo);
    }

    // ==========================================
    // LISTAR PRESTAMOS
    // ==========================================
    public List<Prestamo> listarPrestamos() {

        return prestamoDAO.listar();
    }

    // ==========================================
    // BUSCAR PRESTAMO
    // ==========================================
    public Prestamo buscarPrestamo(
      int id) throws Exception {

        if (id <= 0) {

            throw new IllegalArgumentException(
              "El ID del préstamo no es válido."
            );
        }

        Prestamo prestamo
          = prestamoDAO.buscar(id);

        if (prestamo == null) {

            throw new IllegalArgumentException(
              "El préstamo no existe."
            );
        }

        return prestamo;
    }

    // ==========================================
    // DEVOLVER LIBRO
    // ==========================================
    public boolean devolverLibro(
      int id,
      String fechaDevolucion) throws Exception {

        if (id <= 0) {

            throw new IllegalArgumentException(
              "El ID del préstamo no es válido."
            );
        }

        if (fechaDevolucion == null
          || fechaDevolucion.trim().isEmpty()) {

            throw new IllegalArgumentException(
              "La fecha de devolución es obligatoria."
            );
        }

        // ==========================================
        // 1. BUSCAR EL PRÉSTAMO
        // ==========================================
        Prestamo prestamo
          = prestamoDAO.buscar(id);

        if (prestamo == null) {

            throw new IllegalArgumentException(
              "El préstamo no existe."
            );
        }

        // ==========================================
        // 2. VERIFICAR QUE SIGA PRESTADO
        // ==========================================
        if (!"PRESTADO".equalsIgnoreCase(
          prestamo.getEstado())) {

            throw new IllegalArgumentException(
              "El préstamo ya fue devuelto."
            );
        }

        // ==========================================
        // 3. VERIFICAR SI EXISTE UNA MULTA PENDIENTE
        // ==========================================
        if (multaService.tieneMultasPendientes(
          prestamo.getClienteCedula())) {

            throw new IllegalArgumentException(
              "El cliente tiene una multa pendiente. "
              + "Debe pagarla antes de devolver el libro."
            );
        }

        // ==========================================
        // 4. VERIFICAR SI EL PRÉSTAMO ESTÁ ATRASADO
        // ==========================================
        java.text.SimpleDateFormat formato
          = new java.text.SimpleDateFormat("dd/MM/yyyy");

        java.util.Date fechaLimite
          = formato.parse(prestamo.getFechaLimite());

        java.util.Date fechaDev
          = formato.parse(fechaDevolucion);

        if (fechaDev.after(fechaLimite)) {

            // Generar la multa
            multaService.generarMultaPorAtraso(
              prestamo,
              fechaDevolucion
            );

            // NO devolver el libro
            throw new IllegalArgumentException(
              "El préstamo está atrasado. "
              + "Se generó una multa y debe ser pagada "
              + "antes de devolver el libro."
            );
        }

        // ==========================================
        // 5. DEVOLVER EL LIBRO
        // ==========================================
        boolean resultado
          = prestamoDAO.devolver(
            id,
            fechaDevolucion
          );

        if (!resultado) {

            throw new Exception(
              "No fue posible devolver el libro."
            );
        }

        return true;
    }

    // ==========================================
    // ELIMINAR PRESTAMO
    // ==========================================
    public boolean eliminarPrestamo(
      int id) throws Exception {

        if (id <= 0) {

            throw new IllegalArgumentException(
              "El ID del préstamo no es válido."
            );
        }

        return prestamoDAO.eliminar(id);
    }
}
