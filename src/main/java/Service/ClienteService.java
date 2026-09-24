package Service;

import Datos.ClienteDAO;
import Model.Cliente;
import java.util.List;

public class ClienteService {

    private final ClienteDAO clienteDAO;

    public ClienteService() {
        this.clienteDAO = new ClienteDAO();
    }

    // =========================================================
    // REGISTRAR CLIENTE
    // =========================================================
    public void registrarCliente(Cliente cliente) {

        if (cliente == null) {
            throw new IllegalArgumentException(
                "Los datos del cliente son obligatorios."
            );
        }

        if (cliente.getCedula() == null
                || cliente.getCedula().trim().isEmpty()) {

            throw new IllegalArgumentException(
                "La cédula del cliente es obligatoria."
            );
        }

        if (cliente.getNombre() == null
                || cliente.getNombre().trim().isEmpty()) {

            throw new IllegalArgumentException(
                "El nombre del cliente es obligatorio."
            );
        }

        clienteDAO.guardar(cliente);
    }

    // =========================================================
    // LISTAR CLIENTES
    // =========================================================
    public List<Cliente> listarClientes() {
        return clienteDAO.listar();
    }

    // =========================================================
    // FILTRAR POR CÉDULA
    // =========================================================
    public List<Cliente> filtrarPorCedula(String cedula) {

        if (cedula == null || cedula.trim().isEmpty()) {
            return clienteDAO.listar();
        }

        return clienteDAO.filtrarPorCedula(cedula.trim());
    }

    // =========================================================
    // FILTRAR POR NOMBRE
    // =========================================================
    public List<Cliente> filtrarPorNombre(String nombre) {

        if (nombre == null || nombre.trim().isEmpty()) {
            return clienteDAO.listar();
        }

        return clienteDAO.filtrarPorNombre(nombre.trim());
    }

    // =========================================================
    // BUSCAR CLIENTE
    // =========================================================
    public Cliente buscarCliente(String cedula) {

        if (cedula == null || cedula.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "La cédula del cliente es obligatoria."
            );
        }

        Cliente cliente = clienteDAO.buscar(cedula.trim());

        if (cliente == null) {
            throw new IllegalArgumentException(
                "No se encontró ningún cliente con la cédula: "
                + cedula
            );
        }

        return cliente;
    }

    // =========================================================
    // ELIMINAR CLIENTE
    // =========================================================
    public boolean eliminarCliente(String cedula) {

        if (cedula == null || cedula.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "La cédula del cliente es obligatoria."
            );
        }

        return clienteDAO.eliminar(cedula.trim());
    }

    // =========================================================
    // ACTUALIZAR CLIENTE
    // =========================================================
    public boolean actualizarCliente(Cliente cliente) {

        if (cliente == null) {
            throw new IllegalArgumentException(
                "El objeto cliente no puede ser nulo."
            );
        }

        if (cliente.getCedula() == null
                || cliente.getCedula().trim().isEmpty()) {

            throw new IllegalArgumentException(
                "La cédula del cliente es obligatoria para actualizar."
            );
        }

        if (cliente.getNombre() == null
                || cliente.getNombre().trim().isEmpty()) {

            throw new IllegalArgumentException(
                "El nombre del cliente es obligatorio para actualizar."
            );
        }

        return clienteDAO.actualizar(cliente);
    }

    // =========================================================
    // GENERAR CSV DE CLIENTES
    // =========================================================
    public String generarCsvClientes() throws Exception {

        StringBuilder csv = new StringBuilder();

        // BOM para que Excel reconozca correctamente UTF-8
        csv.append("\uFEFF");

        // =====================================================
        // ENCABEZADOS
        // =====================================================
        csv.append("Cédula;");
        csv.append("Nombre;");
        csv.append("Primer apellido;");
        csv.append("Segundo apellido;");
        csv.append("Teléfono;");
        csv.append("Correo;");
        csv.append("Dirección;");
        csv.append("Estado;");
        csv.append("\n");

        // =====================================================
        // OBTENER CLIENTES
        // =====================================================
        List<Cliente> clientes = clienteDAO.listar();

        // =====================================================
        // GENERAR FILAS
        // =====================================================
        for (Cliente cliente : clientes) {

            csv.append(escaparCSV(cliente.getCedula()));
            csv.append(";");

            csv.append(escaparCSV(cliente.getNombre()));
            csv.append(";");

            csv.append(escaparCSV(cliente.getPrimerApellido()));
            csv.append(";");

            csv.append(escaparCSV(cliente.getSegundoApellido()));
            csv.append(";");

            csv.append(escaparCSV(cliente.getTelefono()));
            csv.append(";");

            csv.append(escaparCSV(cliente.getCorreo()));
            csv.append(";");

            csv.append(escaparCSV(cliente.getDireccion()));
            csv.append(";");

            csv.append(escaparCSV(cliente.getEstado()));
            csv.append(";");

            csv.append("\n");
        }

        return csv.toString();
    }

    // =========================================================
    // ESCAPAR VALORES DEL CSV
    // =========================================================
    private String escaparCSV(Object valor) {

        if (valor == null) {
            return "";
        }

        String texto = valor.toString();

        // Si el texto contiene comillas, las duplicamos
        texto = texto.replace("\"", "\"\"");

        // Encerramos todos los valores entre comillas
        return "\"" + texto + "\"";
    }
}
