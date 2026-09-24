package Main;
import Datos.CrearBD;
import Service.MorosidadService;
import Presentacion.frmInicioSesion;

public class Main {

    public static void main(String[] args) {

        System.out.println("Sistema iniciado");

        try {

            // ==========================================
            // 1. CREAR TABLAS
            // ==========================================
            CrearBD.crearTablas();

            // ==========================================
            // 2. REVISAR MOROSIDAD AUTOMÁTICAMENTE
            // ==========================================
            MorosidadService morosidadService
              = new MorosidadService();

            morosidadService.revisarMorosidad();
        } catch (Exception e) {

            System.out.println(
              "Error al iniciar el sistema: "
              + e.getMessage()
            );
            e.printStackTrace();
        }
        // ==========================================
        // 3. ABRIR INICIO DE SESIÓN
        // ==========================================
        frmInicioSesion pantallaInicio
          = new frmInicioSesion();

        pantallaInicio.setLocationRelativeTo(null);
        pantallaInicio.setVisible(true);
    }
}
