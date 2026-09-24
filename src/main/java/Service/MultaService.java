package Service;

import Datos.MultaDAO;
import Datos.ClienteDAO;
import Model.Multa;
import Model.Prestamo;
import Model.ConfiguracionMorosidad;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.List;
import Datos.PrestamoDAO;

public class MultaService {

    private final MultaDAO multaDAO;
    private final ClienteDAO clienteDAO;
    private final PrestamoDAO prestamoDAO;

    private static final DateTimeFormatter FORMATO_FECHA
      = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public MultaService() {

        this.multaDAO = new MultaDAO();
        this.clienteDAO = new ClienteDAO();
        this.prestamoDAO = new PrestamoDAO();
    }

    // ==========================================
    // REGISTRAR MULTA
    // ==========================================
    public boolean registrarMulta(Multa multa) throws Exception {

        if (multa == null) {

            throw new IllegalArgumentException(
              "La multa es obligatoria."
            );
        }

        if (multa.getPrestamoId() <= 0) {

            throw new IllegalArgumentException(
              "El préstamo es obligatorio."
            );
        }

        if (multa.getMonto() <= 0) {

            throw new IllegalArgumentException(
              "El monto de la multa debe ser mayor a cero."
            );
        }

        if (multa.getEstado() == null
          || multa.getEstado().trim().isEmpty()) {

            multa.setEstado("PENDIENTE");
        }

        boolean resultado = multaDAO.guardar(multa);

        if (resultado
          && "PENDIENTE".equalsIgnoreCase(
            multa.getEstado())) {

            String cedulaCliente
              = multaDAO.buscarCedulaClientePorMulta(
                multa.getId()
              );

            // Si el DAO no devuelve el ID generado,
            // usa el préstamo para obtener la cédula.
            if (cedulaCliente != null) {

                clienteDAO.actualizarEstado(
                  cedulaCliente,
                  "MOROSO"
                );
            }
        }

        return resultado;
    }

    // ==========================================
    // LISTAR TODAS LAS MULTAS
    // ==========================================
    public List<Multa> listarMultas() throws Exception {

        return multaDAO.listar();
    }

    // ==========================================
    // BUSCAR MULTA POR ID
    // ==========================================
    public Multa buscarMulta(int id) throws Exception {

        validarId(id);

        return multaDAO.buscar(id);
    }

    // ==========================================
    // PAGAR MULTA
    // ==========================================
    public boolean pagarMulta(int id) throws Exception {

        validarId(id);

        Multa multa = multaDAO.buscar(id);

        if (multa == null) {

            throw new IllegalArgumentException(
              "La multa no existe."
            );
        }

        if ("PAGADA".equalsIgnoreCase(
          multa.getEstado())) {

            throw new IllegalArgumentException(
              "La multa ya se encuentra pagada."
            );
        }

        // ==========================================
        // 1. OBTENER CLIENTE DE LA MULTA
        // ==========================================
        String cedulaCliente
          = multaDAO.buscarCedulaClientePorMulta(id);

        if (cedulaCliente == null
          || cedulaCliente.trim().isEmpty()) {

            throw new IllegalArgumentException(
              "No se pudo identificar al cliente de la multa."
            );
        }

        // ==========================================
        // 2. PAGAR MULTA
        // ==========================================
        boolean resultado = multaDAO.pagar(id);

        if (!resultado) {
            return false;
        }

        // ==========================================
        // 3. VERIFICAR MULTAS PENDIENTES
        // ==========================================
        boolean sigueMoroso
          = tieneMultasPendientes(cedulaCliente);

        // ==========================================
        // 4. ACTUALIZAR ESTADO DEL CLIENTE
        // ==========================================
        if (sigueMoroso) {

            clienteDAO.actualizarEstado(
              cedulaCliente,
              "MOROSO"
            );

        } else {

            clienteDAO.actualizarEstado(
              cedulaCliente,
              "AL_DIA"
            );
        }

        return true;
    }

    // ==========================================
    // ACTUALIZAR MULTA
    // ==========================================
    public boolean actualizarMulta(
      Multa multa) throws Exception {

        if (multa == null) {

            throw new IllegalArgumentException(
              "La multa es obligatoria."
            );
        }

        if (multa.getId() <= 0) {

            throw new IllegalArgumentException(
              "El ID de la multa no es válido."
            );
        }

        if (multa.getMonto() <= 0) {

            throw new IllegalArgumentException(
              "El monto de la multa debe ser mayor a cero."
            );
        }

        if (multa.getEstado() == null
          || multa.getEstado().trim().isEmpty()) {

            throw new IllegalArgumentException(
              "El estado de la multa es obligatorio."
            );
        }

        return multaDAO.actualizar(multa);
    }

    // ==========================================
    // ELIMINAR MULTA
    // ==========================================
    public boolean eliminarMulta(int id)
      throws Exception {

        validarId(id);

        Multa multa = multaDAO.buscar(id);

        if (multa == null) {

            throw new IllegalArgumentException(
              "La multa no existe."
            );
        }

        return multaDAO.eliminar(id);
    }

    // ==========================================
    // VERIFICAR MULTAS PENDIENTES DEL CLIENTE
    // ==========================================
    public boolean tieneMultasPendientes(
      String clienteCedula) throws Exception {

        validarClienteCedula(clienteCedula);

        List<Multa> multas
          = multaDAO.listarPendientesPorCliente(
            clienteCedula
          );

        return multas != null && !multas.isEmpty();
    }

    // ==========================================
    // LISTAR MULTAS PENDIENTES DEL CLIENTE
    // ==========================================
    public List<Multa> listarMultasPendientes(
      String clienteCedula) throws Exception {

        validarClienteCedula(clienteCedula);

        return multaDAO.listarPendientesPorCliente(
          clienteCedula
        );
    }

    // ==========================================
    // GENERAR MULTA AUTOMÁTICAMENTE
    // ==========================================
    public boolean generarMultaPorAtraso(
      Prestamo prestamo,
      String fechaDevolucion) throws Exception {

        if (prestamo == null) {

            throw new IllegalArgumentException(
              "El préstamo es obligatorio."
            );
        }

        if (fechaDevolucion == null
          || fechaDevolucion.trim().isEmpty()) {

            throw new IllegalArgumentException(
              "La fecha de devolución es obligatoria."
            );
        }

        if (prestamo.getFechaLimite() == null
          || prestamo.getFechaLimite().trim().isEmpty()) {

            throw new IllegalArgumentException(
              "El préstamo no tiene fecha límite."
            );
        }

        // ==========================================
        // 1. CONVERTIR FECHAS
        // ==========================================
        LocalDate fechaLimite
          = LocalDate.parse(
            prestamo.getFechaLimite().trim(),
            FORMATO_FECHA
          );

        LocalDate fechaDev
          = LocalDate.parse(
            fechaDevolucion.trim(),
            FORMATO_FECHA
          );

        // ==========================================
        // 2. CALCULAR DÍAS DE ATRASO
        // ==========================================
        long diasAtraso
          = ChronoUnit.DAYS.between(
            fechaLimite,
            fechaDev
          );

        // ==========================================
        // 3. SI NO HAY ATRASO
        // ==========================================
        if (diasAtraso <= 0) {

            return false;
        }

        // ==========================================
        // 4. OBTENER CONFIGURACIÓN
        // ==========================================
        ConfiguracionMorosidadService configuracionService
          = new ConfiguracionMorosidadService();

        ConfiguracionMorosidad configuracion
          = configuracionService.obtenerConfiguracion();

        if (configuracion == null) {

            throw new Exception(
              "No existe una configuración de morosidad."
            );
        }

        // ==========================================
        // 5. CALCULAR DÍAS COBRABLES
        // ==========================================
        long diasCobrables
          = diasAtraso
          - configuracion.getDiasGracia();

        // ==========================================
        // 6. DENTRO DE LOS DÍAS DE GRACIA
        // ==========================================
        if (diasCobrables <= 0) {

            return false;
        }

        // ==========================================
        // 7. CALCULAR MONTO
        // ==========================================
        double monto;

        if (configuracion.isAcumulativa()) {

            monto
              = configuracion.getMontoBase()
              + (diasCobrables
              * configuracion.getMontoPorDia());

        } else {

            monto
              = configuracion.getMontoBase();
        }

        if (monto <= 0) {

            return false;
        }

        // ==========================================
        // 8. BUSCAR MULTA EXISTENTE
        // ==========================================
        Multa multaExistente
          = multaDAO.buscarPorPrestamo(
            prestamo.getId()
          );

        // ==========================================
        // 9. SI YA EXISTE UNA MULTA
        // ==========================================
        if (multaExistente != null) {

            // Si ya está pagada, no crear otra.
            if ("PAGADA".equalsIgnoreCase(
              multaExistente.getEstado())) {

                return false;
            }

            // Si NO es acumulativa,
            // se mantiene la multa existente.
            if (!configuracion.isAcumulativa()) {

                // Aseguramos que el cliente siga MOROSO.
                clienteDAO.actualizarEstado(
                  prestamo.getClienteCedula(),
                  "MOROSO"
                );

                return false;
            }

            // ==========================================
            // ACTUALIZAR MULTA ACUMULATIVA
            // ==========================================
            multaExistente.setMonto(monto);

            multaExistente.setMotivo(
              "Devolución tardía. "
              + "Días de atraso: "
              + diasAtraso
              + ". Días cobrados: "
              + diasCobrables
            );

            multaExistente.setFechaMulta(
              fechaDevolucion
            );

            boolean resultado
              = multaDAO.actualizar(
                multaExistente
              );

            if (resultado) {

                clienteDAO.actualizarEstado(
                  prestamo.getClienteCedula(),
                  "MOROSO"
                );
            }

            return resultado;
        }

        // ==========================================
        // 10. CREAR NUEVA MULTA
        // ==========================================
        Multa multa = new Multa();

        multa.setPrestamoId(
          prestamo.getId()
        );

        multa.setMonto(
          monto
        );

        multa.setMotivo(
          "Devolución tardía. "
          + "Días de atraso: "
          + diasAtraso
          + ". Días cobrados: "
          + diasCobrables
        );

        multa.setFechaMulta(
          fechaDevolucion
        );

        multa.setEstado(
          "PENDIENTE"
        );

        boolean resultado
          = multaDAO.guardar(
            multa
          );

        // ==========================================
        // 11. MARCAR CLIENTE COMO MOROSO
        // ==========================================
        if (resultado) {

            clienteDAO.actualizarEstado(
              prestamo.getClienteCedula(),
              "MOROSO"
            );
        }

        return resultado;
    }

    // ==========================================
    // VALIDAR ID
    // ==========================================
    private void validarId(int id) {

        if (id <= 0) {

            throw new IllegalArgumentException(
              "El ID de la multa no es válido."
            );
        }
    }

    // ==========================================
    // VALIDAR CÉDULA
    // ==========================================
    private void validarClienteCedula(
      String clienteCedula) {

        if (clienteCedula == null
          || clienteCedula.trim().isEmpty()) {

            throw new IllegalArgumentException(
              "La cédula del cliente es obligatoria."
            );
        }
    }

    // ==========================================
// GENERAR CSV DE MOROSOS
// ==========================================
    public String generarCsvMorosos() throws Exception {

        StringBuilder csv = new StringBuilder();

        // BOM para que Excel reconozca UTF-8
        csv.append("\uFEFF");

        // Encabezados
        csv.append("ID Multa;");
        csv.append("Préstamo;");
        csv.append("Cédula;");
        csv.append("Fecha inicio;");
        csv.append("Fecha límite;");
        csv.append("Días atraso;");
        csv.append("Monto;");
        csv.append("Motivo;");
        csv.append("Estado;");
        csv.append("\n");

        // Obtener multas pendientes
        List<Multa> multas
          = multaDAO.listarTodasPendientes();

        for (Multa multa : multas) {

            Prestamo prestamo
              = prestamoDAO.buscar(
                multa.getPrestamoId()
              );

            if (prestamo == null) {
                continue;
            }

            // Calcular días de atraso
            String diasAtraso
              = calcularDiasAtraso(
                prestamo.getFechaLimite()
              );

            csv.append(escaparCSV(multa.getId()));
            csv.append(";");

            csv.append(
              escaparCSV(
                multa.getPrestamoId()
              )
            );
            csv.append(";");

            csv.append(
              escaparCSV(
                prestamo.getClienteCedula()
              )
            );
            csv.append(";");

            csv.append(
              escaparCSV(
                prestamo.getFechaPrestamo()
              )
            );
            csv.append(";");

            csv.append(
              escaparCSV(
                prestamo.getFechaLimite()
              )
            );
            csv.append(";");

            csv.append(
              escaparCSV(
                diasAtraso
              )
            );
            csv.append(";");

            csv.append(
              escaparCSV(
                multa.getMonto()
              )
            );
            csv.append(";");

            csv.append(
              escaparCSV(
                multa.getMotivo()
              )
            );
            csv.append(";");

            csv.append(
              escaparCSV(
                multa.getEstado()
              )
            );

            csv.append("\n");
        }

        return csv.toString();
    }

    private String calcularDiasAtraso(String fechaStr) {

        if (fechaStr == null || fechaStr.trim().isEmpty()) {
            return "0";
        }

        try {

            fechaStr = fechaStr.trim();

            if (fechaStr.contains(" ")) {
                fechaStr = fechaStr.split(" ")[0];
            }

            if (fechaStr.contains("T")) {
                fechaStr = fechaStr.split("T")[0];
            }

            LocalDate fechaLimite = null;

            String[] formatosPrueba = {
                "yyyy-MM-dd",
                "dd/MM/yyyy",
                "yyyy/MM/dd",
                "dd-MM-yyyy"
            };

            for (String patron : formatosPrueba) {

                try {

                    DateTimeFormatter formato
                      = DateTimeFormatter.ofPattern(patron);

                    fechaLimite
                      = LocalDate.parse(
                        fechaStr,
                        formato
                      );

                    break;

                } catch (Exception e) {
                    // Intentar siguiente formato
                }
            }

            if (fechaLimite == null) {
                return "N/D";
            }

            long dias
              = ChronoUnit.DAYS.between(
                fechaLimite,
                LocalDate.now()
              );

            return dias > 0
              ? String.valueOf(dias)
              : "0";

        } catch (Exception e) {

            return "N/D";
        }
    }

    private String escaparCSV(Object valor) {

        if (valor == null) {
            return "";
        }

        String texto = valor.toString();

        texto = texto.replace("\"", "\"\"");

        return "\"" + texto + "\"";
    }
}
