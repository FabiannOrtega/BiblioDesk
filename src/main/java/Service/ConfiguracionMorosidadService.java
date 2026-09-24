package Service;
import Datos.ConfiguracionMorosidadDAO;
import Model.ConfiguracionMorosidad;

public class ConfiguracionMorosidadService {

    private final ConfiguracionMorosidadDAO configuracionDAO;

    public ConfiguracionMorosidadService() {
        this.configuracionDAO = new ConfiguracionMorosidadDAO();
    }

    public ConfiguracionMorosidad obtenerConfiguracion()
            throws Exception {

        return configuracionDAO.obtener();
    }

    public boolean guardarConfiguracion(
            ConfiguracionMorosidad configuracion)
            throws Exception {

        if (configuracion == null) {
            throw new IllegalArgumentException(
                "La configuración no puede ser nula."
            );
        }

        if (configuracion.getMontoBase() < 0) {
            throw new IllegalArgumentException(
                "El monto base no puede ser negativo."
            );
        }

        if (configuracion.getMontoPorDia() < 0) {
            throw new IllegalArgumentException(
                "El monto por día no puede ser negativo."
            );
        }

        if (configuracion.getDiasGracia() < 0) {
            throw new IllegalArgumentException(
                "Los días de gracia no pueden ser negativos."
            );
        }

        return configuracionDAO.guardar(configuracion);
    }
}