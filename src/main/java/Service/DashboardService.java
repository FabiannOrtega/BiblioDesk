package Service;
import Datos.DashboardDAO;
import java.util.Map;

public class DashboardService {

    private final DashboardDAO dashboardDAO;

    public DashboardService() {
        this.dashboardDAO = new DashboardDAO();
    }

    public Map<String, Integer> obtenerMetricas() {

        try {
            return dashboardDAO.obtenerMetricas();
        } catch (RuntimeException e) {
            throw new RuntimeException(
                "Error al obtener las métricas del dashboard.",
                e
            );
        }
    }
}