package Service;
import Datos.MultaDAO;
import Datos.PrestamoDAO;
import Datos.ClienteDAO;
import Model.ConfiguracionMorosidad;
import Model.Multa;
import Model.Prestamo;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.util.List;

public class MorosidadService {

    private final PrestamoDAO prestamoDAO;
    private final MultaDAO multaDAO;
    private final ClienteDAO clienteDAO;
    private final ConfiguracionMorosidadService configuracionService;

    private static final DateTimeFormatter FORMATO_FECHA =
        DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public MorosidadService() {

        this.prestamoDAO = new PrestamoDAO();
        this.multaDAO = new MultaDAO();
        this.clienteDAO = new ClienteDAO();

        this.configuracionService =
            new ConfiguracionMorosidadService();
    }

    // ==========================================
    // REVISAR MOROSIDAD AUTOMÁTICAMENTE
    // ==========================================
    public void revisarMorosidad() throws Exception {

        // ==========================================
        // 1. OBTENER CONFIGURACIÓN
        // ==========================================
        ConfiguracionMorosidad configuracion =
            configuracionService.obtenerConfiguracion();

        if (configuracion == null) {

            System.out.println(
                "No existe configuración de morosidad."
            );

            return;
        }

        // ==========================================
        // 2. OBTENER PRÉSTAMOS
        // ==========================================
        List<Prestamo> prestamos =
            prestamoDAO.listar();

        if (prestamos == null || prestamos.isEmpty()) {

            System.out.println(
                "No existen préstamos para revisar."
            );

            return;
        }

        // ==========================================
        // INFORMACIÓN GENERAL
        // ==========================================
        System.out.println("====================================");
        System.out.println(
            "PRÉSTAMOS ENCONTRADOS: "
            + prestamos.size()
        );

        for (Prestamo p : prestamos) {

            System.out.println(
                "ID: " + p.getId()
                + " | Estado: " + p.getEstado()
                + " | Cliente: " + p.getClienteCedula()
                + " | Fecha límite: "
                + p.getFechaLimite()
            );
        }

        System.out.println("====================================");

        LocalDate fechaActual = LocalDate.now();

        System.out.println(
            "FECHA ACTUAL: "
            + fechaActual.format(FORMATO_FECHA)
        );

        // ==========================================
        // 3. REVISAR CADA PRÉSTAMO
        // ==========================================
        for (Prestamo prestamo : prestamos) {

            // ==========================================
            // SOLO PRÉSTAMOS PRESTADOS
            // ==========================================
            if (!"PRESTADO".equalsIgnoreCase(
                prestamo.getEstado())) {

                continue;
            }

            // ==========================================
            // VALIDAR FECHA LÍMITE
            // ==========================================
            if (prestamo.getFechaLimite() == null
                || prestamo.getFechaLimite().trim().isEmpty()) {

                System.out.println(
                    "Préstamo #"
                    + prestamo.getId()
                    + " no tiene fecha límite."
                );

                continue;
            }

            LocalDate fechaLimite;

            try {

                fechaLimite = LocalDate.parse(
                    prestamo.getFechaLimite().trim(),
                    FORMATO_FECHA
                );

            } catch (DateTimeParseException e) {

                System.out.println(
                    "Fecha límite inválida en préstamo #"
                    + prestamo.getId()
                    + ": "
                    + prestamo.getFechaLimite()
                );

                continue;
            }

            // ==========================================
            // ¿YA VENCIÓ?
            // ==========================================
            if (!fechaActual.isAfter(fechaLimite)) {

                continue;
            }

            // ==========================================
            // CALCULAR DÍAS DE ATRASO
            // ==========================================
            long diasAtraso =
                ChronoUnit.DAYS.between(
                    fechaLimite,
                    fechaActual
                );

            // ==========================================
            // APLICAR DÍAS DE GRACIA
            // ==========================================
            if (diasAtraso
                <= configuracion.getDiasGracia()) {

                System.out.println(
                    "Préstamo #"
                    + prestamo.getId()
                    + " está vencido, pero todavía "
                    + "está dentro de los días de gracia."
                );

                continue;
            }

            // ==========================================
            // DÍAS QUE GENERAN COBRO
            // ==========================================
            long diasCobro =
                diasAtraso
                - configuracion.getDiasGracia();

            // ==========================================
            // CALCULAR MONTO
            // ==========================================
            double monto;

            if (configuracion.isAcumulativa()) {

                monto =
                    configuracion.getMontoBase()
                    + (
                        diasCobro
                        * configuracion.getMontoPorDia()
                    );

            } else {

                monto =
                    configuracion.getMontoBase();
            }

            // ==========================================
            // MOSTRAR INFORMACIÓN
            // ==========================================
            System.out.println(
                "Préstamo #" + prestamo.getId()
                + " | Días atraso: " + diasAtraso
                + " | Días cobro: " + diasCobro
                + " | Monto base: "
                + configuracion.getMontoBase()
                + " | Monto por día: "
                + configuracion.getMontoPorDia()
                + " | Días gracia: "
                + configuracion.getDiasGracia()
                + " | Monto calculado: "
                + monto
            );

            // ==========================================
            // VALIDAR MONTO
            // ==========================================
            if (monto <= 0) {

                System.out.println(
                    "No se genera multa para el préstamo #"
                    + prestamo.getId()
                    + " porque el monto calculado es 0."
                );

                continue;
            }

            // ==========================================
            // VALIDAR CLIENTE
            // ==========================================
            if (prestamo.getClienteCedula() == null
                || prestamo.getClienteCedula().trim().isEmpty()) {

                System.out.println(
                    "No se puede marcar como moroso "
                    + "el préstamo #"
                    + prestamo.getId()
                    + " porque no tiene cliente."
                );

                continue;
            }

            // ==========================================
            // BUSCAR MULTA EXISTENTE
            // ==========================================
            Multa multaExistente =
                multaDAO.buscarPorPrestamo(
                    prestamo.getId()
                );

            // ==========================================
            // SI NO EXISTE MULTA ? CREAR
            // ==========================================
            if (multaExistente == null) {

                Multa multa = new Multa();

                multa.setPrestamoId(
                    prestamo.getId()
                );

                multa.setMonto(
                    monto
                );

                multa.setMotivo(
                    "Préstamo vencido por "
                    + diasAtraso
                    + " día(s). "
                    + "Días cobrados: "
                    + diasCobro
                );

                multa.setFechaMulta(
                    fechaActual.format(
                        FORMATO_FECHA
                    )
                );

                multa.setEstado(
                    "PENDIENTE"
                );

                boolean creada =
                    multaDAO.guardar(multa);

                if (creada) {

                    // ==================================
                    // MARCAR CLIENTE COMO MOROSO
                    // ==================================
                    boolean clienteActualizado =
                        clienteDAO.actualizarEstado(
                            prestamo.getClienteCedula(),
                            "MOROSO"
                        );

                    System.out.println(
                        "Multa generada para préstamo #"
                        + prestamo.getId()
                        + ": ?"
                        + monto
                    );

                    if (clienteActualizado) {

                        System.out.println(
                            "Cliente "
                            + prestamo.getClienteCedula()
                            + " marcado como MOROSO."
                        );

                    } else {

                        System.out.println(
                            "La multa fue creada, pero "
                            + "no se pudo actualizar el estado "
                            + "del cliente."
                        );
                    }

                } else {

                    System.out.println(
                        "No se pudo generar la multa "
                        + "para el préstamo #"
                        + prestamo.getId()
                    );
                }

                continue;
            }

            // ==========================================
            // SI YA ESTÁ PAGADA
            // ==========================================
            if ("PAGADA".equalsIgnoreCase(
                multaExistente.getEstado())) {

                System.out.println(
                    "La multa del préstamo #"
                    + prestamo.getId()
                    + " ya está pagada."
                );

                continue;
            }

            // ==========================================
            // SI ESTÁ PENDIENTE
            // EL CLIENTE DEBE SER MOROSO
            // ==========================================
            if ("PENDIENTE".equalsIgnoreCase(
                multaExistente.getEstado())) {

                clienteDAO.actualizarEstado(
                    prestamo.getClienteCedula(),
                    "MOROSO"
                );
            }

            // ==========================================
            // SI NO ES ACUMULATIVA
            // ==========================================
            if (!configuracion.isAcumulativa()) {

                System.out.println(
                    "La multa del préstamo #"
                    + prestamo.getId()
                    + " no es acumulativa."
                );

                continue;
            }

            // ==========================================
            // SI EL MONTO NO CAMBIÓ
            // ==========================================
            if (Double.compare(
                multaExistente.getMonto(),
                monto
            ) == 0) {

                System.out.println(
                    "La multa del préstamo #"
                    + prestamo.getId()
                    + " ya tiene el monto correcto: ?"
                    + monto
                );

                continue;
            }

            // ==========================================
            // ACTUALIZAR MULTA ACUMULATIVA
            // ==========================================
            multaExistente.setMonto(
                monto
            );

            multaExistente.setMotivo(
                "Préstamo vencido por "
                + diasAtraso
                + " día(s). "
                + "Días cobrados: "
                + diasCobro
            );

            multaExistente.setFechaMulta(
                fechaActual.format(
                    FORMATO_FECHA
                )
            );

            boolean actualizada =
                multaDAO.actualizar(
                    multaExistente
                );

            if (actualizada) {

                // ==================================
                // MANTENER CLIENTE COMO MOROSO
                // ==================================
                clienteDAO.actualizarEstado(
                    prestamo.getClienteCedula(),
                    "MOROSO"
                );

                System.out.println(
                    "Multa actualizada para préstamo #"
                    + prestamo.getId()
                    + ": ?"
                    + monto
                );

            } else {

                System.out.println(
                    "No se pudo actualizar la multa "
                    + "del préstamo #"
                    + prestamo.getId()
                );
            }
        }

        System.out.println(
            "===================================="
        );

        System.out.println(
            "Revisión de morosidad finalizada."
        );

        System.out.println(
            "===================================="
        );
    }
}
