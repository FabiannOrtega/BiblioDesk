package Util;

import javax.swing.JOptionPane;
import java.awt.Component;

public class ErrorHandler {

    public static void manejar(Component parent, Exception ex) {

        // Error de validación de negocio
        if (ex instanceof IllegalArgumentException) {

            JOptionPane.showMessageDialog(
                parent,
                ex.getMessage(),
                "Atención",
                JOptionPane.WARNING_MESSAGE
            );
            return;
        }
        // Registrar el error técnico
        LogUtil.registrarError(
            "Error crítico en la aplicación",
            ex
        );
        // Mensaje genérico para el usuario
        JOptionPane.showMessageDialog(
            parent,
            "Ocurrió un error inesperado en el sistema.\n"
            + "Por favor, inténtelo nuevamente.\n"
            + "Si el problema persiste, contacte a soporte tecnico.",
            "Error del Sistema",
            JOptionPane.ERROR_MESSAGE
        );
    }
}