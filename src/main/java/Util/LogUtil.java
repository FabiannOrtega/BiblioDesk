package Util;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class LogUtil {

    private static final String ARCHIVO_LOG = "errores.log";

    public static synchronized void registrarError(String mensaje, Exception ex) {
        
        try (
            FileOutputStream fos = new FileOutputStream(ARCHIVO_LOG, true);
            OutputStreamWriter osw = new OutputStreamWriter(fos, StandardCharsets.UTF_8);
            PrintWriter pw = new PrintWriter(osw)
        ) {

            String fechaHora = LocalDateTime.now().format(
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")
            );

            pw.println("--------------------------------------------------");
            pw.println("FECHA: " + fechaHora);
            pw.println("MENSAJE: " + mensaje);

            if (ex != null) {
                pw.println("EXCEPCIÓN: " + ex.getClass().getName());
                pw.println("DETALLE: " + ex.getMessage());
                pw.println("STACK TRACE:");

                ex.printStackTrace(pw);
            }
            pw.println("--------------------------------------------------");
            pw.println();
        } catch (Exception e) {
            System.out.println("ERROR");
        }
    }
}